<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java", "source_sha": "6bd45dc2465ee0df5e40cd7f69c5354ce84dff95", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T00:50:40Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java",
  "source_hash": "2eaa9b7e72956d34eaa22474c9db05df5fada2bafeb7258a37fba054ace6fdce",
  "last_updated": "2026-12-25T00:50:40.145377+00:00",
  "git_sha": "6bd45dc2465ee0df5e40cd7f69c5354ce84dff95",
  "tokens_used": 8083,
  "complexity_score": 4,
  "estimated_review_time_minutes": 14,
  "external_dependencies": [
    "import com.chongnaojihua.brain.BrainSnapshot;",
    "import com.chongnaojihua.brain.MotherBrainThread;",
    "import com.chongnaojihua.brain.SensoryFrameEncoder;",
    "import com.chongnaojihua.agent.TaskManager;",
    "import com.chongnaojihua.system.EggType;",
    "import com.chongnaojihua.system.RelationMode;",
    "import com.chongnaojihua.system.SaturationSystem;",
    "import com.chongnaojihua.world.MotherRegistry;",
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
    "import org.jetbrains.annotations.Nullable;",
    "import net.minecraft.util.ActionResult;",
    "import net.minecraft.util.Hand;",
    "import net.minecraft.item.Items;",
    "import net.minecraft.util.math.Vec3d;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **BroodMotherEntity.java**

---

# BroodMotherEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java`

![Complexity: Medium](https://img.shields.io/badge/Complexity-Medium-yellow) ![Review Time: 14min](https://img.shields.io/badge/Review_Time-14min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

BroodMotherEntity is an entity class that represents a brood mother within the application world. It integrates game-entity lifecycle and behavior management by providing initialization of AI goals, per-tick processing, motor command execution, and interaction handling with players or other entities. The class exposes domain-specific behaviors such as choosing egg types, feeding, breeding item checks, and creation of child entities. It also coordinates with supporting subsystems and components including a brain snapshot, a mother brain thread, a sensory frame encoder, a task manager, a saturation system, and a mother registry.

The entity handles persistence and cleanup through NBT serialization and removal hooks (readCustomDataFromNbt, writeCustomDataToNbt, remove, onDeath), and it exposes getters for internal managers and snapshot state (getSaturationSystem, getTaskManager, getBrainSnapshot). Overall, BroodMotherEntity centralizes the logic for the brood mother's behavior, lifecycle events, interaction responses, and collaboration with the surrounding AI and world systems.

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
| `import com.chongnaojihua.world.MotherRegistry;` | import com.chongnaojihua.world.MotherRegistry; |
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
| `import net.minecraft.util.ActionResult;` | import net.minecraft.util.ActionResult; |
| `import net.minecraft.util.Hand;` | import net.minecraft.util.Hand; |
| `import net.minecraft.item.Items;` | import net.minecraft.item.Items; |
| `import net.minecraft.util.math.Vec3d;` | import net.minecraft.util.math.Vec3d; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Integrates with Minecraft-style entity lifecycle and AI goal system (Entity, EntityType, LookAtEntityGoal, WanderAroundFarGoal).
- Collaborates with separate brain and sensory components (BrainSnapshot, MotherBrainThread, SensoryFrameEncoder) for decision-making.
- Uses structured persistence and lifecycle hooks for save/load and cleanup (readCustomDataFromNbt, writeCustomDataToNbt, remove, onDeath).
- Encapsulates domain-specific subsystems and types (SaturationSystem, TaskManager, EggType, RelationMode, MotherRegistry) to coordinate behavior and state.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Initialize and manage entity AI goals and behaviors (initGoals).
- Advance per-tick processing and motor command execution for the entity (tick, executeMotorCommand).
- Handle interactions and player or entity-triggered actions including feeding, switching modes, and choosing egg types (interactMob, feedMother, chooseEggType, switch).
- Persist and restore entity state through NBT serialization and respond to removal and death events (readCustomDataFromNbt, writeCustomDataToNbt, remove, onDeath).
- Expose access to internal systems and managers used by the entity such as the saturation system, task manager, and brain snapshot (getSaturationSystem, getTaskManager, getBrainSnapshot).


---

## Functions and Classes


### BroodMotherEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

BroodMotherEntity is a data representation class that models a brood mother record within the application.

This class functions as the domain/entity representation of a brood mother within the module, enabling consistent handling of brood mother data across repositories and services. It is the primary object used when interacting with brood mother records in persistence and business logic.

Responsibilities:
- Serve as a container for brood mother related data used across the module.
- Provide a stable structure for persisting brood mother information to storage or mapping from storage.
- Act as a transfer object when passing brood mother data between service, repository, and presentation layers.
- Support serialization and deserialization needs of the module (e.g., for JSON or database mapping).

---



### BroodMotherEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor that creates and initializes a new BroodMotherEntity instance using the provided entity type and the world/context the entity will exist in.

It sets up the entity with the given AnimalEntity subtype information and associates it with the specified World.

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

Initializes and registers the AI goals and behavior tasks for the BroodMotherEntity instance, setting up how the entity will act in the game world (for example movement, targeting, and other goal-driven behaviors).

It configures the entity's goal selectors so it executes its intended behaviors during gameplay.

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

Performs the per-tick update for the BroodMotherEntity, running the entity's regular periodic logic such as state updates, AI progression, movement, timers, and interactions that must be handled each game tick.

This method is called once every tick to advance the entity's behavior and internal state in the game world.

#### Complexity

Not analyzed

---



### executeMotorCommand

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def executeMotorCommand(com.chongnaojihua.brain.MotorCommand command, float confidence):
```

#### Description

Execute a motor control instruction represented by a MotorCommand on this entity, using the provided confidence value to influence how strongly or reliably the command is applied.

The method sends or applies the command to the entity's motor/actuation subsystem and may adjust behavior based on the confidence parameter.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `com.chongnaojihua.brain.MotorCommand command` | `Unknown` | ✅ | — |
| `float confidence` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### interactMob

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def interactMob(PlayerEntity player, Hand hand):
```

#### Description

Handles a player interaction with this mob entity.

It receives the player performing the interaction and which hand they used, and implements the interaction logic and any resulting state changes or effects on the entity or player.


Returns an interaction result indicating the outcome of the interaction (e.g., success, failure, or pass) so the game can determine how to proceed.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `PlayerEntity player` | `Unknown` | ✅ | — |
| `Hand hand` | `Unknown` | ✅ | — |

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

Determines and selects which type of egg the brood mother should produce or use.

This function encapsulates the logic for choosing an egg type based on the BroodMotherEntity's internal state or game rules.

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

Performs behavior selection based on the provided eggType value; it likely switches internal state or chooses actions/processing paths appropriate for that egg type.

The function acts as a dispatcher that applies different logic depending on which eggType is passed in.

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

Provides nutrition to the brood mother by applying the specified amount of nutritional value to the entity.

It uses the given float value to increase or modify the mother entity's internal nutrition/state accordingly.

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

Returns the current saturation system value for this BroodMotherEntity.

It is a simple accessor (getter) that provides external code access to the entity's saturation system property.


The method returns the saturation system value associated with this entity (the specific type is the entity's saturationSystem property).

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

Returns the task manager associated with this BroodMotherEntity.

This is a simple accessor that provides external code access to the entity's task manager field.


The method returns the TaskManager instance (or whatever object is stored in the entity's task manager field) associated with this BroodMotherEntity.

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

Returns the entity's brain snapshot, providing access to the stored representation of the entity's current brain state or related cognitive data.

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

Removes this BroodMotherEntity from the world or game state, performing any necessary cleanup and side effects associated with its removal.

The method uses the provided removal reason to determine how the entity should be removed and what additional processing (such as drops, state updates, or notifications) should occur.


reason identifies why the entity is being removed (for example: despawn, killed, unloaded), and the method may alter its behavior based on that reason to handle different cleanup or drop logic.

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

Reads the entity's custom state and properties from the provided NBT compound so the BroodMotherEntity can restore its persistent data (such as custom attributes, timers, or flags) when loaded from disk or transferred.

Typically this method deserializes values stored in the NBT into the entity's fields.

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

Writes the entity's custom persistent data into the provided NbtCompound so that the BroodMotherEntity's state can be saved (for example when the world is stored).

It serializes any additional fields or properties that need to persist across game loads into the given NBT object.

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

Called when the BroodMotherEntity dies; this method executes the entity's death handling logic using information about what caused the death.

It is responsible for performing any cleanup, effects, or game-state updates that should occur at the moment of death.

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

Creates a child entity in the given server world associated with the provided passive entity (presumably acting as the parent or template).

The method handles instantiation and placement of the new child within the specified ServerWorld.


Returns the created child entity instance, or null if creation fails.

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

Determines whether the provided ItemStack can be used as a breeding item for the BroodMotherEntity.

The method inspects the given stack and returns true if it qualifies as a breeding item and false otherwise.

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
