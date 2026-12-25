<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/world/MotherSpawner.java", "source_sha": "230b79f5a6dbc260d7146b59fa4bbbc35d011795", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T00:50:40Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/world/MotherSpawner.java",
  "source_hash": "4a8df56bd161f8e6e167b8cbfa5e40c89ab0cf216e23b5f2201b0a08526466bd",
  "last_updated": "2026-12-25T00:50:13.112433+00:00",
  "git_sha": "230b79f5a6dbc260d7146b59fa4bbbc35d011795",
  "tokens_used": 3065,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import com.chongnaojihua.entity.BroodMotherEntity;",
    "import com.chongnaojihua.entity.ModEntities;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.util.math.BlockPos;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [world](./README.md) > **MotherSpawner.java**

---

# MotherSpawner.java

> **File:** `src/main/java/com/chongnaojihua/world/MotherSpawner.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This source file provides a small spawn management utility focused on creating BroodMotherEntity instances in a Minecraft ServerWorld. It exposes a trySpawn function that attempts to spawn a BroodMotherEntity (from ModEntities) at a given BlockPos in a ServerWorld and returns a SpawnResult describing the outcome. The module also defines a SpawnResult representation and three helper constructors — success, failed, and rejected — to produce canonical result objects for the different possible outcomes of a spawn attempt.

The file centralizes spawn-related logic and result construction so calling code can invoke trySpawn and handle the returned SpawnResult uniformly. The presence of imports for ServerWorld and BlockPos indicates the spawn operation is intended to run server-side at a specific world position, and the BroodMotherEntity/ModEntities imports identify the specific entity type managed by this utility.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.entity.BroodMotherEntity;` | import com.chongnaojihua.entity.BroodMotherEntity; |
| `import com.chongnaojihua.entity.ModEntities;` | import com.chongnaojihua.entity.ModEntities; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.util.math.BlockPos;` | import net.minecraft.util.math.BlockPos; |

## 📁 Directory

This file is part of the **world** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Factory-style helper functions (success, failed, rejected) for constructing result objects
- Separation of action (trySpawn) from result construction (SpawnResult helpers)
- Server-side spatial operation: uses ServerWorld and BlockPos for world-aware spawning
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Attempt to spawn a BroodMotherEntity at a specified BlockPos within a ServerWorld using trySpawn.
- Provide a SpawnResult type to describe the outcome of a spawn attempt.
- Offer helper constructors success, failed, and rejected to create standardized SpawnResult instances.
- Refer to the BroodMotherEntity and ModEntities imports to ensure the spawn uses the correct entity registration.


---

## Functions and Classes


### MotherSpawner

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def MotherSpawner():
```

#### Description

Creates and initializes a new MotherSpawner instance.

This constructor sets up any internal state required for spawning mother entities within the world module.

#### Complexity

Not analyzed

---



### trySpawn

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def trySpawn(ServerWorld world, BlockPos pos, float yaw):
```

#### Description

Attempts to spawn an entity (likely the "mother" or related mob) into the given server world at the specified block position, orienting it with the provided yaw.

The method performs the necessary checks and placement logic to place the entity into the world environment.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ServerWorld world` | `Unknown` | ✅ | — |
| `BlockPos pos` | `Unknown` | ✅ | — |
| `float yaw` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### SpawnResult

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def SpawnResult(boolean spawned, String message, BroodMotherEntity mother):
```

#### Description

Creates a SpawnResult object that represents the outcome of an attempt to spawn a BroodMotherEntity.

It records whether the spawn succeeded, an informational or error message, and the spawned BroodMotherEntity instance when applicable.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `boolean spawned` | `Unknown` | ✅ | — |
| `String message` | `Unknown` | ✅ | — |
| `BroodMotherEntity mother` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### success

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def success(BroodMotherEntity mother):
```

#### Description

Handles the successful outcome or completion related to a BroodMotherEntity named mother, performing whatever follow-up actions are required when that entity reaches a success state.

Does not return a value; the method performs side effects (void).

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `BroodMotherEntity mother` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### failed

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def failed(String message):
```

#### Description

Indicates or handles a failure condition using the provided message.

The function accepts a textual description of the failure and performs the class's failure-handling behaviour (for example logging, signaling, or cleaning up) based on that message.


message: a String containing a human-readable description of the failure or error to be handled.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `String message` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### rejected

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def rejected(String message):
```

#### Description

Handles a rejection event or condition using the provided message.

The function accepts a textual message that represents the reason or content of the rejection and performs whatever processing the caller expects for a rejected state.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `String message` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
