<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java", "source_sha": "7ef053e8b97f719d2c48a430f8d1ac0b1e68be38", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-24T10:40:19Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java",
  "source_hash": "f96cbb75630f0b168e3a3a5cfdb806cf7e46c43a89f5551d7f12a8a3537e9b61",
  "last_updated": "2026-12-24T10:40:19.248630+00:00",
  "git_sha": "7ef053e8b97f719d2c48a430f8d1ac0b1e68be38",
  "tokens_used": 4824,
  "complexity_score": 2,
  "estimated_review_time_minutes": 6,
  "external_dependencies": [
    "import com.chongnaojihua.brain.BrainSnapshot;",
    "import com.chongnaojihua.brain.MotherBrainThread;",
    "import com.chongnaojihua.brain.SensoryFrameEncoder;",
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.Entity;",
    "import net.minecraft.entity.ai.goal.LookAtEntityGoal;",
    "import net.minecraft.entity.ai.goal.WanderAroundFarGoal;",
    "import net.minecraft.entity.attribute.DefaultAttributeContainer;",
    "import net.minecraft.entity.attribute.EntityAttributes;",
    "import net.minecraft.entity.damage.DamageSource;",
    "import net.minecraft.entity.passive.AnimalEntity;",
    "import net.minecraft.entity.passive.PassiveEntity;",
    "import net.minecraft.entity.player.PlayerEntity;",
    "import net.minecraft.item.ItemStack;",
    "import net.minecraft.nbt.NbtCompound;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.world.World;",
    "import org.jetbrains.annotations.Nullable;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **BroodMotherEntity.java**

---

# BroodMotherEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 6min](https://img.shields.io/badge/Review_Time-6min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

BroodMotherEntity is a game entity class that represents a specialized passive/animal entity with custom behavior, brain snapshot handling, and lifecycle management. The class defines initialization of AI goals, per-tick updates, serialization to and from NBT, and hooks for death and removal. It also exposes breeding-related behavior such as checking breeding items and creating child entities, and integrates with custom brain-related types (BrainSnapshot, MotherBrainThread, SensoryFrameEncoder).

The file consolidates the entity's responsibilities: goal setup (initGoals), runtime updates (tick), persistence (readCustomDataFromNbt, writeCustomDataToNbt), entity destruction handling (onDeath, remove), and reproduction (isBreedingItem, createChild). There is also an accessor for the entity's brain snapshot (getBrainSnapshot) so external systems can obtain a captured representation of the entity's brain state.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.brain.BrainSnapshot;` | import com.chongnaojihua.brain.BrainSnapshot; |
| `import com.chongnaojihua.brain.MotherBrainThread;` | import com.chongnaojihua.brain.MotherBrainThread; |
| `import com.chongnaojihua.brain.SensoryFrameEncoder;` | import com.chongnaojihua.brain.SensoryFrameEncoder; |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.Entity;` | import net.minecraft.entity.Entity; |
| `import net.minecraft.entity.ai.goal.LookAtEntityGoal;` | import net.minecraft.entity.ai.goal.LookAtEntityGoal; |
| `import net.minecraft.entity.ai.goal.WanderAroundFarGoal;` | import net.minecraft.entity.ai.goal.WanderAroundFarGoal; |
| `import net.minecraft.entity.attribute.DefaultAttributeContainer;` | import net.minecraft.entity.attribute.DefaultAttributeContainer; |
| `import net.minecraft.entity.attribute.EntityAttributes;` | import net.minecraft.entity.attribute.EntityAttributes; |
| `import net.minecraft.entity.damage.DamageSource;` | import net.minecraft.entity.damage.DamageSource; |
| `import net.minecraft.entity.passive.AnimalEntity;` | import net.minecraft.entity.passive.AnimalEntity; |
| `import net.minecraft.entity.passive.PassiveEntity;` | import net.minecraft.entity.passive.PassiveEntity; |
| `import net.minecraft.entity.player.PlayerEntity;` | import net.minecraft.entity.player.PlayerEntity; |
| `import net.minecraft.item.ItemStack;` | import net.minecraft.item.ItemStack; |
| `import net.minecraft.nbt.NbtCompound;` | import net.minecraft.nbt.NbtCompound; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.world.World;` | import net.minecraft.world.World; |
| `import org.jetbrains.annotations.Nullable;` | import org.jetbrains.annotations.Nullable; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Integration with Minecraft entity lifecycle and AI goal system (initGoals, tick, onDeath, remove).
- Use of custom brain-related components (BrainSnapshot, MotherBrainThread, SensoryFrameEncoder) implying separation of cognition state from the entity.
- Serialization and deserialization of entity state using NBT methods (readCustomDataFromNbt, writeCustomDataToNbt).
- Breeding and offspring creation API methods typical to AnimalEntity subclasses (isBreedingItem, createChild).
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Initialize and register AI goals and behaviors for the entity via initGoals.
- Perform per-tick updates and runtime logic in tick, including interactions with brain-related components.
- Provide access to a BrainSnapshot representation through getBrainSnapshot for external use.
- Handle persistence by reading and writing custom entity state with readCustomDataFromNbt and writeCustomDataToNbt.
- Manage entity lifecycle events including removal and death via remove and onDeath, and support breeding through isBreedingItem and createChild.


---

## Functions and Classes


### BroodMotherEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

BroodMotherEntity is a data-carrying class that represents a brood mother record within the module.

This class functions as the primary entity model for brood mother information in the file, grounding the module's data layer. Other services and repositories in the module will use BroodMotherEntity to read, write, and manipulate brood mother data.

Responsibilities:
- Encapsulate brood mother data fields and provide a typed structure for that data within the application.
- Act as a transfer object for persisting and retrieving brood mother information from storage or APIs.
- Provide a single, well-defined representation of brood mother domain data to other components in the module.
- Support integration with data-mapping or ORM facilities by serving as the entity model for brood mother records.

---



### BroodMotherEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor that creates and initializes a new BroodMotherEntity instance for the given entity type within the specified world.

It ties the entity to its runtime context so it can be used and managed by the game engine.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `EntityType<? extends AnimalEntity> type` | `Unknown` | ✅ | — |
| `World world` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### initGoals

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def initGoals():
```

#### Description

Initializes the AI goal tasks for the BroodMotherEntity instance.

This method sets up the entity's behavior priorities and registers the goal selectors the entity will use during gameplay.

#### Complexity

Not analyzed

---



### tick

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def tick():
```

#### Description

Performs the per-tick update for the BroodMotherEntity, advancing its internal state, handling time-based behavior, and applying any periodic logic that should run each game tick.

This method is intended to be called once every tick to update movement, AI, timers, or other entity-specific mechanics.

#### Complexity

Not analyzed

---



### getBrainSnapshot

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getBrainSnapshot():
```

#### Description

Returns a snapshot representation of the entity's current brain state.

It provides an immutable or standalone copy of whatever internal 'brain' data the BroodMotherEntity holds so callers can inspect or serialize the AI state without mutating the live entity.


An object containing the current brain snapshot (a copy of the entity's internal brain/state data) suitable for inspection or serialization.

#### Complexity

Not analyzed

---



### remove

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def remove(Entity.RemovalReason reason):
```

#### Description

Removes this BroodMotherEntity from the game world using the supplied removal reason.

The method performs the necessary cleanup and state changes associated with removing the entity.


reason: an Entity.RemovalReason value indicating why the entity is being removed (for example, death, despawn, or other removal causes).

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `Entity.RemovalReason reason` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### readCustomDataFromNbt

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def readCustomDataFromNbt(NbtCompound nbt):
```

#### Description

Reads the entity's custom persistent data from the given NbtCompound and applies it to the BroodMotherEntity instance.

This method restores any saved custom fields and state from the provided NBT data when the entity is loaded.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `NbtCompound nbt` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### writeCustomDataToNbt

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def writeCustomDataToNbt(NbtCompound nbt):
```

#### Description

Serializes the BroodMotherEntity's custom state into the given NbtCompound so the entity's persistent data can be saved to disk or transferred.

This method writes any custom fields or flags that the entity needs to preserve across world saves or network synchronization.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `NbtCompound nbt` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### onDeath

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def onDeath(DamageSource source):
```

#### Description

Called when the BroodMotherEntity dies, this method handles the entity's death logic such as responding to the cause of death, triggering death events, and performing any cleanup, loot drops, or animations associated with the entity's demise.

source is the DamageSource that caused the death; it identifies what killed the entity (for example, an attacker, environmental hazard, or other damage type).

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `DamageSource source` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### createChild

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def createChild(ServerWorld world, PassiveEntity entity):
```

#### Description

Instantiates or spawns a new child entity in the given ServerWorld, using the provided PassiveEntity (presumably a parent or template) as context for creating the offspring.

It handles creating the child entity and placing it into the world environment.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ServerWorld world` | `Unknown` | ✅ | — |
| `PassiveEntity entity` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### isBreedingItem

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def isBreedingItem(ItemStack stack):
```

#### Description

Checks whether the provided ItemStack is a valid breeding item for this BroodMotherEntity.

It tests the given item stack to determine if the entity should treat it as food or a trigger for breeding behavior.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ItemStack stack` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
