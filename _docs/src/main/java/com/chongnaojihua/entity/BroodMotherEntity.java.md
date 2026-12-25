<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java", "source_sha": "950749436051982c7657b199e003b65da6316174", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T01:06:10Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java",
  "source_hash": "83e72cb98d90148d45a1c0e2d7b5db1767323b991ec9a8dfb34c1b85cf2101a7",
  "last_updated": "2026-12-25T01:06:10.074777+00:00",
  "git_sha": "950749436051982c7657b199e003b65da6316174",
  "tokens_used": 8383,
  "complexity_score": 4,
  "estimated_review_time_minutes": 19,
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
    "import net.minecraft.util.math.Vec3d;",
    "import net.minecraft.util.math.BlockPos;",
    "import net.minecraft.util.math.MathHelper;",
    "import com.chongnaojihua.block.ModBlocks;",
    "import com.chongnaojihua.brain.ActionType;",
    "import com.chongnaojihua.brain.MotorCommand;",
    "import net.minecraft.entity.mob.HostileEntity;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **BroodMotherEntity.java**

---

# BroodMotherEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/BroodMotherEntity.java`

![Complexity: Medium](https://img.shields.io/badge/Complexity-Medium-yellow) ![Review Time: 19min](https://img.shields.io/badge/Review_Time-19min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

BroodMotherEntity is an entity class that models a brood mother in the game world. It integrates AI/brain components (BrainSnapshot, MotherBrainThread, SensoryFrameEncoder) and gameplay systems such as task management, hunger/saturation (SaturationSystem), hive discovery/registry, and reproduction (egg selection and child creation). The class contains lifecycle hooks and behaviors: goal initialization, per-tick updates, motor command execution, interaction handling, data serialization/deserialization to NBT, and cleanup on removal or death.

The entity exposes accessor methods for its subsystems (getSaturationSystem, getTaskManager, getBrainSnapshot) and provides logic for hive-related operations (updateCachedHivePos, findNearbyHive, interactMob), feeding, and breeding (isBreedingItem, feedMother, chooseEggType, createChild). It also registers with a MotherRegistry and participates in entity goal AI via initGoals and common goals like LookAtEntityGoal and WanderAroundFarGoal.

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
| `import net.minecraft.util.math.BlockPos;` | import net.minecraft.util.math.BlockPos; |
| `import net.minecraft.util.math.MathHelper;` | import net.minecraft.util.math.MathHelper; |
| `import com.chongnaojihua.block.ModBlocks;` | import com.chongnaojihua.block.ModBlocks; |
| `import com.chongnaojihua.brain.ActionType;` | import com.chongnaojihua.brain.ActionType; |
| `import com.chongnaojihua.brain.MotorCommand;` | import com.chongnaojihua.brain.MotorCommand; |
| `import net.minecraft.entity.mob.HostileEntity;` | import net.minecraft.entity.mob.HostileEntity; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Integrates domain-specific brain and sensory components (BrainSnapshot, MotherBrainThread, SensoryFrameEncoder) for AI behavior.
- Uses subsystem accessors to expose internal managers (SaturationSystem, TaskManager, BrainSnapshot).
- Interacts with a centralized registry for mothers/hives (MotherRegistry).
- Implements Minecraft-style entity lifecycle with tick updates, goals, NBT serialization, and death handling.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Initialize and register AI goals and behavior for the brood mother entity (initGoals).
- Drive per-tick AI and state updates, including brain and motor execution (tick, executeMotorCommand).
- Manage hive interaction and location caching, and locate nearby hives when needed (updateCachedHivePos, findNearbyHive).
- Handle interactions, feeding, breeding, and egg selection to spawn children (interactMob, feedMother, chooseEggType, createChild, isBreedingItem).
- Serialize and deserialize entity state to NBT and handle removal/death lifecycle events (readCustomDataFromNbt, writeCustomDataToNbt, remove, onDeath).


---

## Functions and Classes


### BroodMotherEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

BroodMotherEntity represents a domain entity named BroodMother within the com.chongnaojihua.entity package.

As an entity class in src/main/java/com/chongnaojihua/entity, BroodMotherEntity provides the typed representation of brood mother data for the surrounding module, enabling consistent handling, transfer, and persistence of that data within the application.

Responsibilities:
- Model and encapsulate the BroodMother concept as an application-level entity.
- Carry state related to a brood mother so other parts of the application can read or persist it.
- Act as a simple structured data transfer object between layers of the application (for example, persistence and business logic).

---



### BroodMotherEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def BroodMotherEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor that creates and initializes a new BroodMotherEntity instance using the provided entity type and world context.

It sets up the entity with the given EntityType (which must be a subtype of AnimalEntity) and associates it with the provided World instance.


type specifies the specific EntityType for this BroodMotherEntity (a subtype of AnimalEntity), and world provides the world/environment in which the entity will exist; both are used to initialize the entity's base state.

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

Initializes and registers the goals or AI behavior tasks for the BroodMotherEntity.

This method sets up whatever internal goal structures the entity uses to determine its actions during gameplay.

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

Called once each game update tick to advance and update the BroodMotherEntity's internal state and behavior (e.g., AI, movement, animations, and other per-tick logic).

#### Complexity

Not analyzed

---



### executeMotorCommand

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def executeMotorCommand(MotorCommand command, float confidence):
```

#### Description

Send and apply a MotorCommand to this BroodMotherEntity, using the provided confidence value to influence how strongly or reliably the command is executed.

It interprets the command and causes the entity's motors or movement-related state to change accordingly.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `MotorCommand command` | `Unknown` | ✅ | — |
| `float confidence` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### updateCachedHivePos

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def updateCachedHivePos(ServerWorld world):
```

#### Description

Updates the entity's stored hive position using information from the given server world, refreshing any cached location the BroodMotherEntity uses to reference its hive (for example by searching the world for an active hive and storing its coordinates).

This keeps the entity's cached hive position in sync with the current world state.


world is the server-side world context the method uses to query blocks/entities and locate the hive; it provides access to world data needed to find or validate the hive position.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ServerWorld world` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### findNearbyHive

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def findNearbyHive(ServerWorld world, BlockPos origin):
```

#### Description

Searches the given ServerWorld around the provided origin position for a nearby hive (beehive) location.

It locates and returns a suitable hive block position in the vicinity of the origin so callers can interact with or reference that hive.


Returns the BlockPos of a found nearby hive, or null if no suitable hive is found within the searched area.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ServerWorld world` | `Unknown` | ✅ | — |
| `BlockPos origin` | `Unknown` | ✅ | — |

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

Handles interaction between a player and this mob entity when the player uses an item or the interact control.

It processes the interaction context (which player is interacting and which hand they used) and performs the appropriate behavior for this mob in response.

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

Determines which type of egg the BroodMotherEntity should produce or use.

This function encapsulates the logic for selecting an egg type (for example when the brood mother is about to lay or spawn eggs).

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

Alters the entity's state or behavior based on the provided eggType value; likely selects or applies a configuration, property, or action appropriate for that egg type.

The method serves to change the BroodMotherEntity's internal settings or processing branch according to the eggType argument.


eggType is an identifier indicating which egg variant or category to apply; the method uses this value to determine which state or behavior to select.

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

Feeds the brood mother by providing a specified amount of nutritional input.

The method applies the given nutrition value to the entity, updating its internal state accordingly (for example increasing health, energy, or stored nutrients).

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

Returns the saturationSystem property of this BroodMotherEntity.

This method is a standard getter that provides access to the entity's saturationSystem value.


Returns the current value of the saturationSystem attribute for this BroodMotherEntity.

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

Returns the TaskManager associated with this BroodMotherEntity instance.

This is a simple accessor (getter) for the underlying task manager field.


The method returns the TaskManager object owned by this BroodMotherEntity (the entity's task manager).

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

Returns a snapshot of the entity's brain state.

This accessor provides the current compact representation of the BroodMotherEntity's internal brain data for inspection or serialization.


A representation of the entity's brain snapshot (the current internal brain state) is returned.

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

Removes this BroodMotherEntity from the world, handling any cleanup or state changes associated with its removal.

The method uses the provided reason to determine how the entity should be removed and to trigger any removal-specific behavior.


reason: an Entity.RemovalReason value that indicates why the entity is being removed (for example, player-initiated, despawn, or death) and may influence removal logic or effects.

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

Reads the entity's custom persistent state from the provided NBT compound and restores any custom fields or properties for this BroodMotherEntity.

It parses relevant keys from the NbtCompound and applies them to the entity instance so its state is reconstructed when loading from disk or chunk data.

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

Writes the entity's custom state and properties into the provided NbtCompound so the BroodMotherEntity can persist its custom data when the world is saved or transferred.

This method serializes any extra fields that are not handled by the default entity saving logic into the given NBT compound.


nbt is the NbtCompound object that will be populated with the entity's custom data; it serves as the destination container for serialized state.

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

Handles the entity's death when it takes fatal damage from the given source.

This method performs the necessary death logic for the BroodMotherEntity such as reacting to the cause of death, running death-related effects, and any cleanup or drop/spawn behavior tied to dying.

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

Creates and spawns a child entity in the given ServerWorld using the provided PassiveEntity as the parent or template.

It handles initializing and placing the new child entity into the specified world context.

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

Determines whether the provided ItemStack qualifies as a breeding item for this entity.

The method evaluates the item stack and returns whether it should be considered a valid item to trigger breeding behavior.


stack is the ItemStack to test; it represents the item (and quantity) being checked to see if it is a valid breeding item.

Returns a boolean indicating whether the given ItemStack is considered a breeding item (true) or not (false).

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
