<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/CarrierBeeEntity.java", "source_sha": "5de80abd7890981e606ae2cfa3c160ec2070a3c0", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-22T10:21:56Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/CarrierBeeEntity.java",
  "source_hash": "bbbcdc7d69da23a15e8ee039783625e047383b1b903569773e94ed8d55cc3a58",
  "last_updated": "2026-12-22T10:21:40.538431+00:00",
  "git_sha": "5de80abd7890981e606ae2cfa3c160ec2070a3c0",
  "tokens_used": 3375,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import com.chongnaojihua.block.ModBlocks;",
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.ai.goal.WanderAroundFarGoal;",
    "import net.minecraft.entity.attribute.DefaultAttributeContainer;",
    "import net.minecraft.entity.attribute.EntityAttributes;",
    "import net.minecraft.entity.passive.AnimalEntity;",
    "import net.minecraft.entity.passive.PassiveEntity;",
    "import net.minecraft.item.ItemStack;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.util.math.BlockPos;",
    "import net.minecraft.world.World;",
    "import org.jetbrains.annotations.Nullable;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **CarrierBeeEntity.java**

---

# CarrierBeeEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/CarrierBeeEntity.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This Java source defines a CarrierBeeEntity class that represents a custom passive animal entity in the game world. The class provides entity lifecycle and behavior hooks: a constructor to instantiate the entity, an initGoals method to register AI movement or behavior goals (such as wandering), a tick method to update per-tick logic, createChild to produce offspring when breeding occurs on the server, and isBreedingItem to determine which items allow breeding. The entity integrates with game systems through imports such as WanderAroundFarGoal for AI, DefaultAttributeContainer and EntityAttributes for attribute setup, and interacts with the mod's block set (ModBlocks) as well as Minecraft core types like ItemStack, ServerWorld, World and BlockPos.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.block.ModBlocks;` | import com.chongnaojihua.block.ModBlocks; |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.ai.goal.WanderAroundFarGoal;` | import net.minecraft.entity.ai.goal.WanderAroundFarGoal; |
| `import net.minecraft.entity.attribute.DefaultAttributeContainer;` | import net.minecraft.entity.attribute.DefaultAttributeContainer; |
| `import net.minecraft.entity.attribute.EntityAttributes;` | import net.minecraft.entity.attribute.EntityAttributes; |
| `import net.minecraft.entity.passive.AnimalEntity;` | import net.minecraft.entity.passive.AnimalEntity; |
| `import net.minecraft.entity.passive.PassiveEntity;` | import net.minecraft.entity.passive.PassiveEntity; |
| `import net.minecraft.item.ItemStack;` | import net.minecraft.item.ItemStack; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.util.math.BlockPos;` | import net.minecraft.util.math.BlockPos; |
| `import net.minecraft.world.World;` | import net.minecraft.world.World; |
| `import org.jetbrains.annotations.Nullable;` | import org.jetbrains.annotations.Nullable; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Extends Minecraft passive/animal entity types (AnimalEntity / PassiveEntity)
- Uses goal-based AI by registering WanderAroundFarGoal and similar goals
- Implements server-side child creation using ServerWorld
- References attribute setup via DefaultAttributeContainer and EntityAttributes
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Construct and represent a Carrier Bee passive animal entity in the world (CarrierBeeEntity constructor).
- Register and initialize AI goals that control the entity's autonomous behavior (initGoals).
- Run per-tick update logic for the entity (tick).
- Handle breeding mechanics by creating child entities server-side (createChild) and by checking valid breeding items (isBreedingItem).


---

## Functions and Classes


### CarrierBeeEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

CarrierBeeEntity is a domain entity class that represents a carrier-bee concept within the module.

This class functions as the primary data model for carrier-bee information in the file, providing the structured representation other components in the module rely on for processing and persistence.

Responsibilities:
- Hold and represent carrier-bee related data as a single cohesive object.
- Provide a stable data structure for use by persistence, service, and presentation layers.
- Act as the canonical data carrier when transferring carrier-bee information between parts of the application.
- Serve as the unit of data that can be mapped to storage or serialized for communication.

---



### CarrierBeeEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def CarrierBeeEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor that creates a new CarrierBeeEntity instance, initializing the entity with the provided EntityType and World context.

It sets up the underlying AnimalEntity state and any default entity behavior by passing these parameters to the superclass initialization.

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

Initializes the AI goal and behavior tasks for the CarrierBee entity by registering the goals this entity should follow (such as movement, targeting, and interactions).

This method sets up the entity's behavioral priorities and how it will act in the game world.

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

Runs the per-tick update for the CarrierBeeEntity, performing the entity's regular logic such as updating movement, AI goals, state transitions, counters, and any time-based animation or interaction behavior each game tick.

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

Creates a new child entity in the given server world using the provided passive entity as the parent or template.

This method instantiates and initializes the offspring so it exists and is tracked in the supplied ServerWorld.


Returns the newly created child PassiveEntity instance representing the offspring created in the given ServerWorld.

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

Determines whether the provided ItemStack can be used as a breeding item for a CarrierBeeEntity.

It checks the given stack against the entity's allowed breeding items and returns a boolean result.


stack is the ItemStack to test; it represents the item (and its count/metadata) that may be used to initiate breeding behavior.

Returns true if the ItemStack is a valid breeding item for the CarrierBeeEntity, otherwise returns false.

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
