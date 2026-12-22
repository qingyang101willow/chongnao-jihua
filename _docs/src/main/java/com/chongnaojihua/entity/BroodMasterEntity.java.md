<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/BroodMasterEntity.java", "source_sha": "13c818282f8df03352a0a6c4774ebe14537d6b1e", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-22T10:21:56Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/BroodMasterEntity.java",
  "source_hash": "bd673b774fce699e48d380b30cc00558e6ab7124ec00fc33b2babce3f3179af7",
  "last_updated": "2026-12-22T10:21:42.328866+00:00",
  "git_sha": "13c818282f8df03352a0a6c4774ebe14537d6b1e",
  "tokens_used": 3532,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.ai.goal.LookAtEntityGoal;",
    "import net.minecraft.entity.ai.goal.WanderAroundFarGoal;",
    "import net.minecraft.entity.attribute.DefaultAttributeContainer;",
    "import net.minecraft.entity.attribute.EntityAttributes;",
    "import net.minecraft.entity.passive.AnimalEntity;",
    "import net.minecraft.entity.passive.PassiveEntity;",
    "import net.minecraft.entity.player.PlayerEntity;",
    "import net.minecraft.item.ItemStack;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.util.math.Box;",
    "import net.minecraft.world.World;",
    "import org.jetbrains.annotations.Nullable;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **BroodMasterEntity.java**

---

# BroodMasterEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/BroodMasterEntity.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This Java source defines a single entity class, BroodMasterEntity, intended for use in a Minecraft-like environment. The class extends the games passive/animal entity model and encapsulates behavior related to AI goals, ticking updates, breeding and child creation, and enforcement of population limits for master brood entities. The entity integrates with the game world and server-side contexts (ServerWorld), inspects nearby entities via Box queries, and interacts with players and ItemStack instances for breeding checks.

The class provides initialization of AI goals (initGoals), per-tick behavior (tick), and breeding-related operations including detecting valid breeding items (isBreedingItem), creating offspring (createChild), and enforcing a cap on the number of master brood entities within an area (enforceMasterLimit). It also references default attribute configuration and entity attribute types through DefaultAttributeContainer and EntityAttributes, and uses common AI goals such as LookAtEntityGoal and WanderAroundFarGoal to govern behavior in the world context.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.ai.goal.LookAtEntityGoal;` | import net.minecraft.entity.ai.goal.LookAtEntityGoal; |
| `import net.minecraft.entity.ai.goal.WanderAroundFarGoal;` | import net.minecraft.entity.ai.goal.WanderAroundFarGoal; |
| `import net.minecraft.entity.attribute.DefaultAttributeContainer;` | import net.minecraft.entity.attribute.DefaultAttributeContainer; |
| `import net.minecraft.entity.attribute.EntityAttributes;` | import net.minecraft.entity.attribute.EntityAttributes; |
| `import net.minecraft.entity.passive.AnimalEntity;` | import net.minecraft.entity.passive.AnimalEntity; |
| `import net.minecraft.entity.passive.PassiveEntity;` | import net.minecraft.entity.passive.PassiveEntity; |
| `import net.minecraft.entity.player.PlayerEntity;` | import net.minecraft.entity.player.PlayerEntity; |
| `import net.minecraft.item.ItemStack;` | import net.minecraft.item.ItemStack; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.util.math.Box;` | import net.minecraft.util.math.Box; |
| `import net.minecraft.world.World;` | import net.minecraft.world.World; |
| `import org.jetbrains.annotations.Nullable;` | import org.jetbrains.annotations.Nullable; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Extends game entity classes (AnimalEntity/PassiveEntity) and composes AI goals (LookAtEntityGoal, WanderAroundFarGoal).
- Interacts with both client/world and server contexts (World, ServerWorld) and uses spatial queries (Box) to manage nearby entities.
- Encapsulates breeding lifecycle responsibilities: item checks, child creation, and population control.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Initialize and register AI behavior goals for the BroodMasterEntity via initGoals.
- Perform per-tick updates and world-aware behavior through the tick method.
- Determine whether a given ItemStack qualifies as a breeding item with isBreedingItem.
- Create offspring entities when breeding conditions are met using createChild.
- Limit the population of master brood entities in an area by enforcing counts with enforceMasterLimit.


---

## Functions and Classes


### BroodMasterEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

BroodMasterEntity is a domain entity class representing a 'brood master' within the com.chongnaojihua.entity package.

This class functions as the primary domain object for brood master information in the module, providing a centralized representation that other components can consume or persist. It anchors brood-master-related data structures within the com.chongnaojihua.entity package.

Responsibilities:
- Model and encapsulate brood master data as a single cohesive object.
- Act as a transferable data container between layers (e.g., persistence, service, and presentation).
- Provide a clear, typed representation of brood master state for use throughout the module.

---



### BroodMasterEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def BroodMasterEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Creates and initializes a new BroodMasterEntity instance for the given entity type within the specified world.

It sets up the entity's base AnimalEntity state using the provided type and world context.


type specifies the EntityType (a subtype of AnimalEntity) that defines this entity's characteristics and behavior; world is the game World instance where the entity will exist and interact.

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

Initializes the goal-related state for a BroodMasterEntity instance, setting up or resetting any internal goal fields or collections the entity uses to track its goals.

This prepares the entity to start with a known default or empty set of goals.

#### Complexity

Not analyzed

---



### enforceMasterLimit

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def enforceMasterLimit():
```

#### Description

Ensures that the BroodMasterEntity complies with the configured or business-rule limit on the number (or status) of masters.

When invoked, it applies checks and adjustments needed to enforce that limit for this entity instance.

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

Performs the periodic update for a BroodMasterEntity each game tick.

This method advances internal timers, updates entity state, and handles any per-tick behavior such as movement, AI decisions, or interactions with the world relevant to the BroodMaster.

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

Creates a child entity in the supplied ServerWorld using the provided PassiveEntity as the reference or parent.

This method handles instantiation and placement of the child related to this BroodMasterEntity within the given world.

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

Determines whether the provided ItemStack qualifies as a breeding item for the BroodMaster entity.

It checks the given item stack against whatever criteria the entity uses to identify items that can be used for breeding.


Returns a boolean indicating whether the supplied ItemStack is considered a valid breeding item (true) or not (false).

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
