<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/CommonWormEntity.java", "source_sha": "6a89ad877a65185f72ee9adc9e5a5cd803214056", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-22T10:21:56Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/CommonWormEntity.java",
  "source_hash": "632dcc402c7dae99cc5a9892cf52c0e29d59aad90d932274e82d0c6f3f808f85",
  "last_updated": "2026-12-22T10:21:46.295686+00:00",
  "git_sha": "6a89ad877a65185f72ee9adc9e5a5cd803214056",
  "tokens_used": 2894,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.ai.goal.LookAtEntityGoal;",
    "import net.minecraft.entity.ai.goal.WanderAroundFarGoal;",
    "import net.minecraft.entity.attribute.DefaultAttributeContainer;",
    "import net.minecraft.entity.attribute.EntityAttributes;",
    "import net.minecraft.entity.mob.PathAwareEntity;",
    "import net.minecraft.entity.passive.AnimalEntity;",
    "import net.minecraft.entity.passive.PassiveEntity;",
    "import net.minecraft.entity.player.PlayerEntity;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.world.World;",
    "import org.jetbrains.annotations.Nullable;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **CommonWormEntity.java**

---

# CommonWormEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/CommonWormEntity.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This Java source file defines a CommonWormEntity, a custom Minecraft mob entity that integrates with the game's entity and AI systems. The class exposes a constructor for instantiation, an initGoals method to register AI goals such as wandering and looking at other entities, a createChild method to produce offspring when breeding, and an isBreedingItem method to determine which item(s) trigger breeding behavior. The entity works with Minecraft server and world types and references attribute registration helpers so it can be given movement and other attributes compatible with PathAwareEntity/PassiveEntity behavior.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.ai.goal.LookAtEntityGoal;` | import net.minecraft.entity.ai.goal.LookAtEntityGoal; |
| `import net.minecraft.entity.ai.goal.WanderAroundFarGoal;` | import net.minecraft.entity.ai.goal.WanderAroundFarGoal; |
| `import net.minecraft.entity.attribute.DefaultAttributeContainer;` | import net.minecraft.entity.attribute.DefaultAttributeContainer; |
| `import net.minecraft.entity.attribute.EntityAttributes;` | import net.minecraft.entity.attribute.EntityAttributes; |
| `import net.minecraft.entity.mob.PathAwareEntity;` | import net.minecraft.entity.mob.PathAwareEntity; |
| `import net.minecraft.entity.passive.AnimalEntity;` | import net.minecraft.entity.passive.AnimalEntity; |
| `import net.minecraft.entity.passive.PassiveEntity;` | import net.minecraft.entity.passive.PassiveEntity; |
| `import net.minecraft.entity.player.PlayerEntity;` | import net.minecraft.entity.player.PlayerEntity; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.world.World;` | import net.minecraft.world.World; |
| `import org.jetbrains.annotations.Nullable;` | import org.jetbrains.annotations.Nullable; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Uses Minecraft entity API classes (e.g., PathAwareEntity, PassiveEntity, EntityType) to implement a game entity.
- Registers AI goals via methods from net.minecraft.entity.ai.goal (WanderAroundFarGoal, LookAtEntityGoal).
- Separates breeding logic into isBreedingItem and createChild to support multiplayer/server contexts (ServerWorld import).
- Uses attribute registration types (DefaultAttributeContainer, EntityAttributes) to define entity capabilities.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Provide a concrete entity type implementation named CommonWormEntity with a matching constructor for game instantiation.
- Register AI goals and behavior via initGoals, using goal classes like WanderAroundFarGoal and LookAtEntityGoal to control movement and attention.
- Support breeding interactions by exposing isBreedingItem to check valid breeding items and createChild to produce a new CommonWormEntity offspring.
- Integrate with Minecraft attribute and entity systems so the worm can be added to server and world environments and have appropriate attributes set.


---

## Functions and Classes


### CommonWormEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

CommonWormEntity is a domain/entity class used to represent a common worm record within the application.

This class functions as the module's entity representation for common worm data, forming the bridge between the application's business logic and its storage/transfer mechanisms. It is a foundational data object used wherever worm records need to be created, read, updated, or passed between components.

Responsibilities:
- Model the persistent state for a common worm as a Java object.
- Provide a structure for mapping worm data to and from storage or transmission formats.
- Act as a simple data carrier between the persistence layer and other parts of the application.
- Support serialization and deserialization of worm records when interacting with APIs or databases.

---



### CommonWormEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def CommonWormEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor that creates a new CommonWormEntity object initializing it with the provided entity type and the world (world context) in which the entity will exist.

It ties this worm entity instance to its specific EntityType and World so it can be used and simulated by the game engine.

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

Initializes the entity's AI or behavioral goal components.

This function sets up whatever goal tasks or selectors the CommonWormEntity should use during its lifecycle.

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

Creates and spawns a child entity in the provided server world that is associated with the given passive entity.

It handles constructing the child instance and initializing any necessary relationship or state between the parent (the provided PassiveEntity) and the new child.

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
def isBreedingItem(net.minecraft.item.ItemStack stack):
```

#### Description

Determines whether the given ItemStack is considered a valid breeding item for this CommonWormEntity.

It is used to check if the supplied item can trigger breeding behavior for the entity.


Returns true if the provided ItemStack qualifies as a breeding item for the entity, otherwise returns false.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `net.minecraft.item.ItemStack stack` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
