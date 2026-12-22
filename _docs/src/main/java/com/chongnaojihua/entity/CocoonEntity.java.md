<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/CocoonEntity.java", "source_sha": "ab106ab97ac485015725d768e7ab13722176d571", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-22T10:21:56Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/CocoonEntity.java",
  "source_hash": "e22052e4933aa8bf8976add4190e8340e6852a4cb902f9680e46bfbe6537842c",
  "last_updated": "2026-12-22T10:21:56.152932+00:00",
  "git_sha": "ab106ab97ac485015725d768e7ab13722176d571",
  "tokens_used": 4521,
  "complexity_score": 1,
  "estimated_review_time_minutes": 6,
  "external_dependencies": [
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.attribute.DefaultAttributeContainer;",
    "import net.minecraft.entity.attribute.EntityAttributes;",
    "import net.minecraft.entity.passive.AnimalEntity;",
    "import net.minecraft.entity.passive.PassiveEntity;",
    "import net.minecraft.item.ItemStack;",
    "import net.minecraft.nbt.NbtCompound;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.world.World;",
    "import org.jetbrains.annotations.Nullable;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **CocoonEntity.java**

---

# CocoonEntity.java

> **File:** `src/main/java/com/chongnaojihua/entity/CocoonEntity.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 6min](https://img.shields.io/badge/Review_Time-6min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

CocoonEntity is a game entity class representing a cocoon-like passive animal in the world. It provides construction and state management for a cocoon instance (including an internal cocoon type), updates its behavior each tick, and can transition from its cocoon state into a hatched state. The class exposes methods to read and write its persistent state to NBT so instances can be saved and loaded, and it integrates with server-side world logic for hatching behavior and child creation when breeding occurs.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.attribute.DefaultAttributeContainer;` | import net.minecraft.entity.attribute.DefaultAttributeContainer; |
| `import net.minecraft.entity.attribute.EntityAttributes;` | import net.minecraft.entity.attribute.EntityAttributes; |
| `import net.minecraft.entity.passive.AnimalEntity;` | import net.minecraft.entity.passive.AnimalEntity; |
| `import net.minecraft.entity.passive.PassiveEntity;` | import net.minecraft.entity.passive.PassiveEntity; |
| `import net.minecraft.item.ItemStack;` | import net.minecraft.item.ItemStack; |
| `import net.minecraft.nbt.NbtCompound;` | import net.minecraft.nbt.NbtCompound; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.world.World;` | import net.minecraft.world.World; |
| `import org.jetbrains.annotations.Nullable;` | import org.jetbrains.annotations.Nullable; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Implements a game-entity lifecycle with per-tick updates and server-side actions (tick, hatch, ServerWorld usage).
- Uses NBT serialization methods to persist entity state (readCustomDataFromNbt, writeCustomDataToNbt).
- Provides simple getter/setter accessors for internal state (setCocoonType, getCocoonType).
- Includes breeding/offspring creation pattern common to passive animal entities (createChild, isBreedingItem).
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Construct and initialize a CocoonEntity instance via the CocoonEntity constructor.
- Store and expose a cocoon type through setCocoonType and getCocoonType accessors.
- Drive per-tick behavior and lifecycle progression in the tick method and perform the hatch transition in hatch.
- Serialize and deserialize cocoon state to persistent storage using writeCustomDataToNbt and readCustomDataFromNbt.
- Support breeding logic by creating offspring with createChild and accepting breeding items via isBreedingItem.


---

## Functions and Classes


### CocoonEntity

![Type: Concrete](https://img.shields.io/badge/Type-Concrete-green)

#### Description

CocoonEntity is a plain Java entity class that models a cocoon concept within the com.chongnaojihua.entity package.

As an entity class in src/main/java/com/chongnaojihua/entity, CocoonEntity defines the data shape that other components in the module rely on for cocoon information. It centralizes the cocoon data model so that repositories, services, and controllers can operate against a consistent type.

Responsibilities:
- Provide a structured data container for cocoon-related attributes used across the module.
- Act as a transfer object between persistence, service, and presentation layers.
- Enable consistent handling and passing of cocoon data within application workflows.
- Serve as the canonical in-memory representation of a cocoon record for business logic and data access code.

---



### CocoonEntity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def CocoonEntity(EntityType<? extends AnimalEntity> type, World world):
```

#### Description

Constructor that creates and initializes a new CocoonEntity instance of the specified entity type within the given world context.

It sets up the entity with the provided EntityType (a subtype of AnimalEntity) and associates it with the supplied World object.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `EntityType<? extends AnimalEntity> type` | `Unknown` | ✅ | — |
| `World world` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### setCocoonType

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def setCocoonType(CocoonType cocoonType):
```

#### Description

Sets the cocoon type for this CocoonEntity instance by assigning the provided CocoonType value to the entity's cocoon type field.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `CocoonType cocoonType` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### getCocoonType

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getCocoonType():
```

#### Description

Returns the cocoonType property of this CocoonEntity instance.

It provides access to the stored cocoon type value for the entity.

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

Performs the per-tick update for this CocoonEntity.

This method advances the entity's internal state each game tick (for example handling aging, behavior updates, movement, animation, or interactions with the world).

#### Complexity

Not analyzed

---



### hatch

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def hatch():
```

#### Description

Performs the hatch operation for a CocoonEntity, triggering the transition of the entity from a cocoon state to its hatched state.

This likely updates internal state and any related properties or side effects associated with hatching.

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

Reads and applies the entity's custom serialized state from the given NBT compound.

This method restores any custom fields or properties of the CocoonEntity from the provided NBT data when the entity is being loaded or deserialized.


nbt: an NbtCompound containing the serialized data for the entity; the method extracts relevant keys from this compound to restore the entity's custom state.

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

Serializes this entity's custom state and writes it into the provided NbtCompound so the entity's data can be saved to disk or transferred over the network.

The method adds any custom fields (such as timers, flags, or other entity-specific values) into the given NbtCompound for persistent storage.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `NbtCompound nbt` | `Unknown` | ✅ | — |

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

Creates a child entity associated with this cocoon in the provided server world, using the supplied passive entity as the parent or template for the new child.

This method performs the in-world spawning and initialization of that child.


world is the server-side world context where the child will be spawned; entity is the PassiveEntity used as the parent or template for the child (providing properties or relations for the new entity).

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

Determines whether the provided ItemStack can be used as a breeding item for this CocoonEntity.

It checks the given item stack and returns true if it qualifies as a breeding item for the entity, false otherwise.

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
