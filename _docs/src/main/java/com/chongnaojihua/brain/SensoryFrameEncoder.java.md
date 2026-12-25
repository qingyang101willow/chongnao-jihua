<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/brain/SensoryFrameEncoder.java", "source_sha": "e552d1dba118e400cf6e6ff36cd5f69827186d4e", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T01:06:10Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/brain/SensoryFrameEncoder.java",
  "source_hash": "f040221cd0d351fdf67ab4018de2ef554b1bf6566d2d5eb4c031fee97d487081",
  "last_updated": "2026-12-25T01:05:40.341444+00:00",
  "git_sha": "e552d1dba118e400cf6e6ff36cd5f69827186d4e",
  "tokens_used": 2352,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import net.minecraft.entity.Entity;",
    "import net.minecraft.entity.ItemEntity;",
    "import net.minecraft.entity.LivingEntity;",
    "import net.minecraft.entity.mob.HostileEntity;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.util.math.BlockPos;",
    "import net.minecraft.util.math.Box;",
    "import java.util.UUID;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [brain](./README.md) > **SensoryFrameEncoder.java**

---

# SensoryFrameEncoder.java

> **File:** `src/main/java/com/chongnaojihua/brain/SensoryFrameEncoder.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This source file provides functionality to encode a snapshot of in-game sensory information from a Minecraft server world into a compact representation. It references Minecraft server types such as ServerWorld, Entity, ItemEntity, LivingEntity, HostileEntity, BlockPos, Box and UUID to gather spatial and entity-specific data. The module exposes an encoder entry point together with numeric clamping helpers that constrain values to specified ranges, and a constructor-style symbol for initializing the encoder context.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import net.minecraft.entity.Entity;` | import net.minecraft.entity.Entity; |
| `import net.minecraft.entity.ItemEntity;` | import net.minecraft.entity.ItemEntity; |
| `import net.minecraft.entity.LivingEntity;` | import net.minecraft.entity.LivingEntity; |
| `import net.minecraft.entity.mob.HostileEntity;` | import net.minecraft.entity.mob.HostileEntity; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.util.math.BlockPos;` | import net.minecraft.util.math.BlockPos; |
| `import net.minecraft.util.math.Box;` | import net.minecraft.util.math.Box; |
| `import java.util.UUID;` | import java.util.UUID; |

## 📁 Directory

This file is part of the **brain** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Interacts directly with Minecraft server-side domain types (ServerWorld, Entity, LivingEntity, HostileEntity, ItemEntity, BlockPos, Box, UUID).
- Organizes functionality as a small collection of module-level functions: one constructor-like symbol, one main encoding function, and two numeric utility helpers.
- Focused on numeric bounding via dedicated clamp helpers to ensure encoded values fall within expected ranges.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Construct an encoder instance (SensoryFrameEncoder) that holds whatever context is required to produce sensory frames.
- Encode a sensory frame from a ServerWorld and a reference Entity, returning a compact representation of nearby entities, items, positions and related data.
- Provide a clamp(value, min, max) helper to bound unsigned or general numeric values within a given inclusive range.
- Provide a clampSigned(value, min, max) helper to bound signed numeric values within a given inclusive range.


---

## Functions and Classes


### SensoryFrameEncoder

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def SensoryFrameEncoder():
```

#### Description

Constructs a new SensoryFrameEncoder object.

This initializes an instance of the SensoryFrameEncoder class so it can be used to encode sensory frames.

#### Complexity

Not analyzed

---



### encode

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def encode():
```

#### Description

Encodes an in-memory sensory frame structure into its serialized form suitable for transmission or storage.

This function transforms the sensory frame's fields into the encoder's output format (for example a byte buffer or byte array) following the encoder's protocol and layout rules.


Returns the serialized representation of the sensory frame (for example a byte array or ByteBuffer) containing the encoded fields ready for transmission or storage.

#### Complexity

Not analyzed

---



### clamp

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def clamp(float value):
```

#### Description

Restricts the given floating-point value to a predefined allowable range and returns the adjusted value.

In other words, it ensures the input does not exceed the function's internal minimum or maximum limits.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float value` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### clampSigned

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def clampSigned(float value):
```

#### Description

Constrains the input floating-point value to the allowed signed range and returns the result.

In other words, it ensures the provided value does not exceed the predefined negative or positive bounds for signed values.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float value` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
