# 虫巢计划 - 架构设计文档

> 1.1.0.8 修订：成年虫共享 `InsectEntity` 饱食度与存档字段，能寻找并食用附近可用掉落食物；饥饿会造成逐渐伤害。母虫繁殖改由脑线程根据威胁、饱食度、食物储备、巢穴空间和虫种比例生成确定性意图；Registry 持久化最后位置，`/brood repair` 安全清理已确认的陈旧登记，`/brood repair force` 仅供管理员处理无法验证的卸载登记。
> 1.1.0.7 修订：狩猎虫不再主动选取生物为目标，只保留受击反击；任务按意图类别复用并更新目标，避免每 Tick 重复堆积；母虫外观和虫茧孵化反馈得到区分；喂食反馈包含实际增加值与粒子/音效。
> 1.1.0.6 修订：有效蜂巢缓存不再因母虫离巢而丢弃，并跨区块卸载和实体存档保留；`IDLE` 明确停止水平运动，`BUILD` 当前仅用于移动到建造位置，不执行方块放置；`/brood status` 报告感官采样耗时。
> 1.1.0.5 修订：主线程执行完整运动指令并限制速度；蜂巢位置使用缓存和限频搜索；Registry 跟踪维度并区分永久移除与跨维度传送；Worker 在后续帧到达时可恢复；状态查询跨所有已加载维度读取母虫实体。
> 1.1.0.4 修订：母虫以服务器持久化 `MotherRegistry` 保持全存档唯一；生成、繁殖和母虫卵入口统一要求世界加入成功后才提交副作用；主线程消费 `MotorCommand`；脑线程只接收不可变 `SensoryFrame`。

> 版本：Review-1.1  
> 适用阶段：第一阶段 - 搭神经管道，造会动的母虫  
> 参考实现：blendi-remade/fly-brain-minecraft  
> 更新：2026-11-26（修复 P0 线程安全问题）

---

## 1. 总体架构图

```mermaid
flowchart TB
    subgraph 主线程[主线程 - 每Tick]
        A[World Tick] --> B[SensoryFrameEncoder.encode]
        B --> C[SensoryFrame]
        C --> D[覆盖待处理的最新感官帧]
        H[读取BrainSnapshot] --> I[执行MotorCommand]
        I --> J[BroodMotherEntity]
    end

    subgraph 脑线程[共享后台脑线程]
        D --> E[MotherBrainThread.brainCycle]
        E --> F[规则推理]
        F --> G[产出 BrainSnapshot]
        G --> K[原子发布BrainSnapshot]
    end

    K -.->|AtomicReference| H

    style 主线程 fill:#e3f2fd,stroke:#1565c0
    style 脑线程 fill:#fff3e0,stroke:#ef6c00
```

**ASCII 版本：**

```
┌─────────────────────────────────────────────────────────────────┐
│                    主线程 (Main Thread) - 每 Tick                │
│  ┌──────────┐   ┌────────────────┐   ┌──────────────┐           │
│  │ World    │──▶│ SensoryFrame   │──▶│ 最新感官帧槽    │           │
│  │ Tick     │   │ .encode()      │   │ (latest only)│           │
│  └──────────┘   └────────────────┘   └──────┬───────┘           │
│                                              │                   │
│  ┌────────────────┐   ┌──────────────┐      │                   │
│  │ BroodMother    │◀──│ BrainSnapshot │◀────┘                   │
│  │ 执行指令       │   │ (AtomicReference) │                      │
│  └────────────────┘   └──────────────┘                           │
└─────────────────────────────────────────────────────────────────┘
                               ▲
                               │ 有新帧时唤醒
                               │
┌─────────────────────────────────────────────────────────────────┐
│                    脑线程 (Brain Thread) - 最新帧驱动            │
│  ┌──────────────┐   ┌────────────────┐   ┌──────────────────┐  │
│  │ 读取最新帧   │──▶│ 规则推理       │──▶│ 产出 BrainSnapshot│  │
│  └──────────────┘   └────────────────┘   └────────┬─────────┘  │
│                                                    │             │
│                                          ┌─────────▼─────────┐  │
│                                          │ 写入BrainSnapshot │  │
│                                          │ (原子引用更新)     │  │
│                                          └───────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

---

## 2. 线程安全约束（核心规则）

### 2.1 Brain Thread Safety Rules

> **MotherBrainThread 不允许直接访问任何 Minecraft World/Entity 对象。**
> 所有神经推理必须基于 SensoryFrame 快照数据。

### 2.2 禁止访问的类

```java
// ❌ 脑线程禁止访问
World
ServerWorld
Entity
PathfinderMob
Chunk
BlockEntity
```

### 2.3 允许访问的类

```java
// ✅ 仅允许以下数据类型
SensoryFrame
MotorCommand
BrainSnapshot
Intent
```

### 2.4 Intent 禁止持有 Entity 引用

```java
// ❌ 错误设计
public final Entity targetEntity;

// ✅ 正确设计：使用 UUID
public final UUID targetEntityId;
```

查找方式由主线程执行：
```java
world.getEntity(uuid)
```

---

## 3. 五层职责说明

| 层级 | 名称 | 职责 | 核心类/接口 | 运行线程 |
|------|------|------|-------------|----------|
| **L1** | 世界接口层 | 从游戏世界采样状态，编码为标准化感官帧 | `SensoryFrameEncoder`, `SensoryFrame` | 主线程 |
| **L2** | 母虫神经层 | 中央处理单元，接收感官帧，输出运动指令 | `MotherBrainThread`, `BrainSnapshot` | 独立后台线程 |
| **L3** | 意图提取层 | 根据感官快照产生意图和动作指令 | `Intent`, `IntentType`, `MotorCommand` | 脑线程内 |
| **L4** | 子代理层 | 当前实现 Scout 与 Warrior 两个任务代理；Harvester 与 Brood 尚未实现 | `ScoutAgent`, `WarriorAgent`, `TaskManager` | 主线程 |
| **L5** | 普通虫实体层 | 成年虫共享基础饱食度、觅食和饥饿损伤；统一任务执行和结果汇报尚未完成 | `InsectEntity`, `CommonWormEntity`, `HunterBeeEntity`, `CarrierBeeEntity`, `BroodMasterEntity` | 主线程 |

### 第一阶段最小实现范围（L1-L2-L3 核心闭环）
- ✅ **L1**：`SensoryFrame` + `SensoryFrameEncoder`
- ✅ **L2**：`MotherBrainThread` + `AtomicReference<BrainSnapshot>`
- ✅ **L3**：`Intent` / `IntentType` + `MotorCommand`
- ◐ **L4**：Scout/Warrior 基础代理已实现；Harvester/Brood 和完整任务执行闭环待后续阶段
- ⏳ **L5**：普通虫群的完整任务执行与反馈闭环待后续阶段

狩猎虫默认仅自主漫游，不会主动锁定敌对生物；`RevengeGoal` 允许其在自身受到攻击后反击。当前尚无把母虫派发的狩猎任务绑定到狩猎虫实体的完整执行器。

---

## 4. 核心数据结构

### 4.1 SensoryFrame（感官帧）

当前 `SensoryFrame` 是记录类型，包含 Tick、实体 UUID、视觉/本体感觉/化学/空间数组、附近实体数量、威胁与资源密度，以及母虫和蜂巢位置。

- **生产者**：`SensoryFrameEncoder.encode()` (主线程)
- **消费者**：`MotherBrainThread` (共享后台 Worker)

### 4.2 BrainSnapshot（神经快照，双缓冲）

`BrainSnapshot` 保存生成 Tick、`MotorCommand`、`Intent`、置信度和时间戳；快照通过 UUID 对应的 `AtomicReference` 发布。

### 4.3 Intent（高层意图，sealed interface）

`Intent` 使用 `IntentType`、目标方块位置或目标 UUID、优先级和参数表描述当前意图，不保存 `Entity` 引用。

### 4.4 MotorCommand（运动指令）

`MotorCommand` 是记录类型，包含目标速度向量、偏航/俯仰变化、跳跃/冲刺标志、`ActionType` 和动作强度。

---

## 5. 线程调度方案

### 5.1 线程模型

| 线程 | 名称 | 调度方式 | 周期 | 核心职责 |
|------|------|----------|------|----------|
| 主线程 | `Server Thread` | Minecraft Tick 驱动 | 每 Tick | 世界采样、执行 `MotorCommand`、实体更新 |
| 脑线程 | `MotherBrainThread` | 单个共享后台 Worker | 最新帧到达时 | 神经推理、快照生成；不访问 World/Entity |

每只母虫只保留一个待处理最新感官帧，避免积压旧帧。蜂巢位置由实体缓存；缓存失效后每 200 Tick 最多搜索一次附近 17×17×17 区域，缓存有效时不重复搜索。
缓存记录随母虫 NBT 保存。目标方块所在区块未加载时不会读取方块状态或丢弃缓存；区块已加载且目标不再是蜂巢方块时才使缓存失效。离开蜂巢距离不影响缓存有效性。

### 5.2 生命周期管理

脑 Worker 是共享 daemon 线程；创建母虫或提交帧时会确保 Worker 存活。实体永久移除时清理该 UUID 的快照和待处理帧；跨维度迁移时保留快照，避免释放全局母虫登记。

---

## 6. 最新帧队列与诊断

### 6.1 实际帧调度

```java
// MotherBrainThread keeps one latest SensoryFrame per UUID and a pending UUID queue.
```

The current implementation does not use a ring buffer or maintain dropped-frame counters. `SensoryFrameEncoder` tracks the last and maximum successful sample duration and total sample count. `/brood status` reports the registered mother's UUID, dimension, loaded state, brain-frame age, worker state, pending frame count, sample timings, saturation, and task count across all loaded dimensions. Population counts remain scoped to the command's current dimension and nearby range.

`TaskManager` reuses the active task for a repeated intent type and refreshes its target instead of appending one task per sensory frame. Terminal and expired tasks are removed during each entity tick. This bounds active entries by the number of supported intent types, while task execution remains a separate incomplete feature.


---

## 7. 消息流时序

```
时间轴                 主线程 (Minecraft Tick)          脑线程 (最新帧驱动)
────────────────────────────────────────────────────────────────────────────
N                    编码感官帧并覆盖待处理帧
                       读取 BrainSnapshot
                       在主线程执行 MotorCommand
                       ─────────────────────────────────▶ 取出最新感官帧
N+1                    编码下一帧                        生成并发布新快照
                       执行最新可用快照                  等待下一个待处理 UUID
```

---

## 8. 后续扩展接口 (规划中，尚未完整实现)

### 8.1 L4 四子代理接口

```java
// Planned additions: HarvesterAgent, BroodAgent and a task execution feedback loop.
```

当前 `SubAgent` 接口仅由 `ScoutAgent` 和 `WarriorAgent` 实现。`BUILD` 动作目前只消费速度向量作为前往建造位置的移动指令；`MotorCommand` 尚无方块/材料参数，因此不会修改世界或放置方块。`IDLE` 将水平速度设为零并关闭冲刺。

成年虫有各自持久化的饱食度。母虫、普通虫、狩猎虫、工虫和指挥虫会寻找附近的牛肉、猪排、腐肉、蜂蜜瓶、苹果或小麦掉落物；附近有敌对生物时会暂停觅食。饱食度归零后逐渐受到伤害。玩家仍可右键向母虫喂食，满饱食度或无实际增益时不会消耗食物。

母虫繁殖不是单靠冷却触发：脑线程在风险较低、饱食度和局部巢穴空间满足条件时，根据附近虫群结构和可见食物选择工虫、狩猎虫或指挥虫类型。每次生成仍在主线程执行，并在世界加入失败时退还饱食度。食物库存目前仅统计附近掉落物，尚未实现虫巢储存、工虫运输与跨区域供给。

Registry 记录母虫最后所在维度与方块位置。`/brood repair` 仅在母虫最后所在区块已加载且实体确实不存在时清除登记；区块卸载和缺少旧版位置数据均保守保留。管理员可显式执行 `/brood repair force` 清除无法验证的登记，但若母虫实际仅处于卸载区块，之后加载时可能出现第二只，因此应优先使用普通修复命令。

### 8.2 信息素系统接口（预留）

```java
public interface PheromoneField {
    void emit(UUID sourceId, PheromoneType type, float intensity);
    PheromoneReading sample(float x, float y, float z);
}

public enum PheromoneType {
    EXPLORE, BATTLE, RESOURCE, RETREAT
}
```

---

## 9. 文档维护

- **位置**：项目根目录 `ARCHITECTURE.md` 与 `src/main/resources/ARCHITECTURE.md` 同步
- **更新触发**：架构变更、新增层级、线程模型调整
- **审核**：Chief 审核，机仆1 确认可编译，大肥鱼 批准

---

*文档由 机仆2 整理，基于架构审查清单 Review-1 更新*
