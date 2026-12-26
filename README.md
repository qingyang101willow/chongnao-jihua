# 虫族设想模组 - 虫巢计划 v1.1.0.8

Fabric 1.21.1 虫族生态模组。

## 包含内容

- 母虫：由脑线程基于生存状态与虫群结构决策产卵，并掉落母虫卵资源
- 指挥虫：全世界最多保留 4 只
- 狩猎虫：无任务时漫游、不主动攻击；受攻击后反击
- 工虫：在地面建造虫巢方块
- 虫卵：按类型孵化成指挥虫、狩猎虫或工虫
- 虫巢方块：加速虫卵孵化并提供方块交互

## 使用

```bash
chmod +x gradlew
JAVA_HOME=/usr/lib/jvm/java-21-openjdk-amd64 ./gradlew build
```

游戏内使用 `/spawnbrood` 生成野生母虫。
使用 `/brood status` 查看母虫、指挥虫、狩猎虫、工虫和虫卵数量。
管理员可使用 `/brood repair` 检查并安全修复母虫登记；`/brood repair force` 会忽略卸载区块风险并强制清除登记。

## 快速开始

1. Fork 本仓库
2. 复制 `.github/workflows/build.yml` 到你的项目
3. 修改 `gradle.properties` 中的版本号
4. Push 代码触发自动构建

## 文件说明

- `.github/workflows/build.yml` - GitHub Actions 工作流配置
- `gradle/wrapper/` - Gradle Wrapper 文件
- `build.gradle` - Gradle 构建脚本
- `gradle.properties` - 项目属性配置

## 构建产物

构建成功后，JAR 文件可在 Actions Artifacts 中下载。

## 开发文档

- [模组开发关键设定提取](docs/虫巢计划_模组开发关键设定提取.md)
- [第一阶段代码级实现计划](docs/虫巢计划_第一阶段代码级实现计划.md)
