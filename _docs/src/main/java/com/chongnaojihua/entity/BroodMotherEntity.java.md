<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java", "source_sha": "c721bf250bac6c7c9c0a9da49d8dd77ddae66ad9", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-22T10:21:56Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java",
  "source_hash": "644afcc3ca0e1b3fd0c2a996f597257d7e23259f5764de4536ba3bc073e76826",
  "last_updated": "2026-12-22T10:21:43.619168+00:00",
  "git_sha": "c721bf250bac6c7c9c0a9da49d8dd77ddae66ad9",
  "tokens_used": 3784,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.ai.goal.LookAtEntityGoal;",
    "import net.minecraft.entity.ai.goal.WanderAroundFarGoal;",
    "import net.minecraft.entity.attribute.DefaultAttributeContainer;",
    "import net.minecraft.entity.attribute.EntityAttributes;",
    "import net.minecraft.entity.damage.DamageSource;",
    "import net.minecraft.entity.passive.AnimalEntity;",
    "import net.minecraft.entity.passive.PassiveEntity;",
    "import net.minecraft.entity.player.PlayerEntity;",
    "import net.minecraft.item.ItemStack;",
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

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

BroodMotherEntity is a custom Minecraft entity implementation that models a passive, breedable animal with AI goals, lifecycle handling, and child-creation behavior. The class exposes a constructor and overrides or provides methods to initialize AI goals (initGoals), perform per-tick updates (tick), handle death events (onDeath), spawn offspring (createChild), and determine valid breeding items (isBreedingItem). The implementation ties into Minecraft systems such as entity attributes, damage sources, player interaction, item stacks, and server/world contexts.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.ai.goal.LookAtEntityGoal;` | import net.minecraft.entity.ai.goal.LookAtEntityGoal; |
| `import net.minecraft.entity.ai.goal.WanderAroundFarGoal;` | import net.minecraft.entity.ai.goal.WanderAroundFarGoal; |
| `import net.minecraft.entity.attribute.DefaultAttributeContainer;` | import net.minecraft.entity.attribute.DefaultAttributeContainer; |
| `import net.minecraft.entity.attribute.EntityAttributes;` | import net.minecraft.entity.attribute.EntityAttributes; |
| `import net.minecraft.entity.damage.DamageSource;` | import net.minecraft.entity.damage.DamageSource; |
| `import net.minecraft.entity.passive.AnimalEntity;` | import net.minecraft.entity.passive.AnimalEntity; |
| `import net.minecraft.entity.passive.PassiveEntity;` | import net.minecraft.entity.passive.PassiveEntity; |
| `import net.minecraft.entity.player.PlayerEntity;` | import net.minecraft.entity.player.PlayerEntity; |
| `import net.minecraft.item.ItemStack;` | import net.minecraft.item.ItemStack; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.world.World;` | import net.minecraft.world.World; |
| `import org.jetbrains.annotations.Nullable;` | import org.jetbrains.annotations.Nullable; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Integrates with Minecraft entity attribute system (DefaultAttributeContainer, EntityAttributes).
- Registers AI goals using goal classes (LookAtEntityGoal, WanderAroundFarGoal).
- Uses lifecycle hooks common to game entities: constructor, tick, onDeath, and child-creation methods.
- Interacts with player and item APIs (PlayerEntity, ItemStack) and server/world contexts (ServerWorld, World).
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Construct and represent a BroodMother entity instance within a World (constructor BroodMotherEntity).
- Register and configure AI behavior for the entity via initGoals, including look and wandering goals.
- Perform regular per-tick updates for the entity's state via tick.
- React to death events and any associated logic using onDeath, integrating with DamageSource.
- Support breeding mechanics by identifying valid breeding items (isBreedingItem) and creating offspring in the server world (createChild).


---

## Functions and Classes


### BroodMotherEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

BroodMotherEntity is a domain entity class that represents a brood mother record within the application.

This class functions as the domain model for brood mother information in the module, acting as the canonical data structure used by repositories, services, and controllers when working with brood mother data. It centralizes the representation of brood mother state for the file and surrounding package.

Responsibilities:
- Encapsulate the data fields that describe a brood mother (identity, attributes, and state) within the application domain.
- Provide a structured data object that can be transferred between layers (persistence, service, and presentation) of the module.
- Serve as the primary type for persistence mapping and retrieval operations related to brood mother records.

---



### BroodMotherEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructs a new BroodMotherEntity instance for the game world.

It initializes the entity with the provided entity type and the world context so the entity is properly created and registered within that world.


type specifies the specific EntityType (a subtype of AnimalEntity) being constructed, and world is the World instance in which the entity will exist and operate.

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

Initializes the entity's AI goal and target selectors for the BroodMotherEntity, setting up the behavior tasks and priorities the entity will use during gameplay.

This typically registers movement, attack, look, and target acquisition goals so the entity can act autonomously.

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

Called once per game tick to update the BroodMotherEntity's internal state and behaviour.

This method advances time-dependent logic such as AI tasks, movement, animation progress, cooldowns, and other per-tick updates required to keep the entity functioning correctly in the world.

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

Called when the BroodMotherEntity dies; handles the entity's death event and performs any necessary cleanup or death-related logic such as playing death effects, dropping loot, updating state, or notifying other systems.

source is the DamageSource that caused the death, providing context about how the entity was killed (for example, by another entity, environmental damage, or a specific attack).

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

Creates a child (offspring) associated with this BroodMotherEntity in the given server world, using the provided PassiveEntity as the parent, mate, or template for the new child.

This method is responsible for instantiating and placing the child entity into the specified ServerWorld.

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

Checks whether the given ItemStack can be used as a breeding item for the BroodMotherEntity.

It tests the provided item stack against the entity's accepted breeding items and returns true when it is a valid breeding item.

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
