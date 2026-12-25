<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java", "source_sha": "a09aa753d94d5c83da47025b43b69d5493a1e434", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T00:22:12Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java",
  "source_hash": "bb4d98ad64bd67407851d805e306617aeac3e56ea7ee1bad1cdeb491a7b0e61c",
  "last_updated": "2026-12-25T00:22:12.805481+00:00",
  "git_sha": "a09aa753d94d5c83da47025b43b69d5493a1e434",
  "tokens_used": 6927,
  "complexity_score": 2,
  "estimated_review_time_minutes": 10,
  "external_dependencies": [
    "import com.chongnaojihua.brain.BrainSnapshot;",
    "import com.chongnaojihua.brain.MotherBrainThread;",
    "import com.chongnaojihua.brain.SensoryFrameEncoder;",
    "import com.chongnaojihua.agent.TaskManager;",
    "import com.chongnaojihua.system.EggType;",
    "import com.chongnaojihua.system.RelationMode;",
    "import com.chongnaojihua.system.SaturationSystem;",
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

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 10min](https://img.shields.io/badge/Review_Time-10min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

BroodMotherEntity is an entity class that models a "brood mother" within the application's game or simulation layer. The class integrates gameplay systems such as a brain snapshot and mother brain thread, a sensory frame encoder, a task manager, and a saturation system, and it ties into Minecraft entity concepts (EntityType, Entity, AI goals). It exposes lifecycle and behavior hooks — including goal initialization, per-tick updates, breeding and egg selection logic, serialization/deserialization via NBT, and death/removal handling — as well as accessors for its internal subsystems (saturation system, task manager, brain snapshot).

The entity includes routines for deciding egg types and switching states, accepting feeding interactions, spawning children, and determining breeding items. Its responsibilities are oriented around managing internal state and subsystems (brain, tasks, saturation), integrating with the host game's AI goal system, and persisting/restoring its state across save/load and lifecycle events like removal or death.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.brain.BrainSnapshot;` | import com.chongnaojihua.brain.BrainSnapshot; |
| `import com.chongnaojihua.brain.MotherBrainThread;` | import com.chongnaojihua.brain.MotherBrainThread; |
| `import com.chongnaojihua.brain.SensoryFrameEncoder;` | import com.chongnaojihua.brain.SensoryFrameEncoder; |
| `import com.chongnaojihua.agent.TaskManager;` | import com.chongnaojihua.agent.TaskManager; |
| `import com.chongnaojihua.system.EggType;` | import com.chongnaojihua.system.EggType; |
| `import com.chongnaojihua.system.RelationMode;` | import com.chongnaojihua.system.RelationMode; |
| `import com.chongnaojihua.system.SaturationSystem;` | import com.chongnaojihua.system.SaturationSystem; |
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

- Integrates with external subsystems for cognition and tasks (BrainSnapshot, MotherBrainThread, SensoryFrameEncoder, TaskManager).
- Follows typical game-entity lifecycle methods (initGoals, tick, onDeath, remove).
- Provides explicit serialization/deserialization hooks using NBT (readCustomDataFromNbt, writeCustomDataToNbt).
- Interacts with the host game's AI goal framework (LookAtEntityGoal, WanderAroundFarGoal).
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Initialize and register AI goals for the brood mother via initGoals.
- Perform per-tick updates and drive ongoing entity behavior in tick.
- Select egg types and manage breeding-related state with chooseEggType, switch, and isBreedingItem.
- Handle interactions such as feeding (feedMother) and child creation (createChild).
- Expose and manage internal subsystems: getSaturationSystem, getTaskManager, and getBrainSnapshot, and persist state with readCustomDataFromNbt/writeCustomDataToNbt.


---

## Functions and Classes


### BroodMotherEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

BroodMotherEntity represents the domain entity for a brood mother within the com.chongnaojihua.entity package.

As an entity class in the module, BroodMotherEntity is the canonical data model for brood mother records and is used wherever brood mother state must be created, stored, retrieved, or passed between components.

Responsibilities:
- Model the brood mother concept as an entity within the application's domain.
- Serve as the data carrier for brood mother information between layers (for example, persistence, service, and presentation).
- Participate in persistence operations (e.g., being mapped to a database table or document) and serialization/deserialization as needed.
- Provide a single, centralized representation of brood mother data to ensure consistency across the module.

---



### BroodMotherEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor for the BroodMotherEntity class that creates a new BroodMotherEntity instance tied to a specific EntityType and the game World.

It initializes the entity with the provided type and world context (typically by delegating to the superclass AnimalEntity constructor).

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

Initializes the entity's AI goal list and registers the behavior goals this BroodMotherEntity should run.

This method sets up the various tasks and priorities the entity will use to select actions during gameplay.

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

Updates the BroodMotherEntity once per game tick.

This method advances the entity's internal state such as AI, movement, animation, and any time-based behaviors that must be evaluated every tick.

#### Complexity

Not analyzed

---



### chooseEggType

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def chooseEggType():
```

#### Description

Selects or determines which type of egg the brood mother should produce or use.

The function encapsulates the logic for choosing an egg type based on the brood mother's state or related criteria.

#### Complexity

Not analyzed

---



### switch

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def switch(eggType):
```

#### Description

Performs a switch operation using the provided eggType value.

The function uses the eggType parameter to determine and execute a particular switching behavior within the BroodMotherEntity context.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `eggType` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### feedMother

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def feedMother(float nutrition):
```

#### Description

Provides nutrition to the brood mother by applying the given amount of nutritional value.

It updates the mother entity's state to reflect being fed with the specified nutrition level.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float nutrition` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### getSaturationSystem

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getSaturationSystem():
```

#### Description

Returns the value of the saturationSystem property from the BroodMotherEntity.

This is a simple accessor method (getter) for that field.


The current value of the saturationSystem field from this entity.

#### Complexity

Not analyzed

---



### getTaskManager

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getTaskManager():
```

#### Description

Getter method that returns the task manager associated with this BroodMotherEntity instance.

It provides access to the entity's taskManager property.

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

Retrieves a snapshot of the BroodMotherEntity's internal brain state.

This method provides a current, read-only capture of whatever data structure represents the entity's brain.


Returns the current brain snapshot object representing the BroodMotherEntity's internal cognitive/state information.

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

Removes this BroodMotherEntity from the world for the given removal reason.

It triggers whatever cleanup and state changes are associated with removing an entity according to that reason.


reason: an Entity.RemovalReason value that indicates why the entity is being removed (for example killed, unloaded, explicit discard, etc.), allowing the method to handle cleanup appropriately based on the cause.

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

Reads the entity's custom persistent data from the given NBT compound and restores the BroodMotherEntity's internal state from that serialized data.

This is used when loading the entity from disk or when synchronizing stored properties after deserialization.


nbt is the NbtCompound that contains the serialized data for the entity; the method extracts values from this compound to repopulate the entity's fields.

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

Serializes the BroodMotherEntity's custom state and data into the provided NbtCompound so that the entity's persistent properties can be saved.

This method writes any additional fields or gameplay-relevant information specific to BroodMotherEntity into the NBT structure for storage or world saving.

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

Called when the BroodMotherEntity dies, this method handles the entity's death logic and any side effects that should occur at the moment of death.

It uses information about what caused the death to determine appropriate behavior.


source provides the DamageSource that caused the entity's death (e.g., what or what type of damage killed it), which the method can use to tailor death handling.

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

Creates a child entity in the given ServerWorld using the provided PassiveEntity.

This method handles instantiation or spawning of a child related to the BroodMotherEntity within the specified world context.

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

Checks whether the given ItemStack is considered a valid breeding item for the BroodMotherEntity.

This function is used to determine if the provided item can be used to initiate or influence breeding behavior.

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
