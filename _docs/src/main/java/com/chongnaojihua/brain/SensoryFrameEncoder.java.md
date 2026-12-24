<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/brain/SensoryFrameEncoder.java", "source_sha": "d8202c0cd2b3bfefd3e283c325c2dde8f380fa58", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-24T10:40:19Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/brain/SensoryFrameEncoder.java",
  "source_hash": "1aa5c24c78812210793899a55b0a6251782a10e0bcc328d9cdc5817aed292281",
  "last_updated": "2026-12-24T10:40:03.262392+00:00",
  "git_sha": "d8202c0cd2b3bfefd3e283c325c2dde8f380fa58",
  "tokens_used": 1833,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import net.minecraft.entity.Entity;",
    "import net.minecraft.entity.mob.HostileEntity;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.util.math.BlockPos;",
    "import net.minecraft.util.math.Box;"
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

This source file provides a small utility for producing encoded sensory frames in a Minecraft server context. It exposes three top-level functions: SensoryFrameEncoder, encode, and clamp. The implementation interacts with server-side game types (ServerWorld, Entity, HostileEntity, BlockPos, Box) to collect and convert spatial and entity information from the world into an encoded representation suitable for downstream consumption by other systems in the codebase.

The encode function is the primary operation for creating a sensory snapshot: it queries entities and world geometry within spatial bounds and applies value normalization via the clamp helper. SensoryFrameEncoder acts as the enclosing constructor or entry point that assembles or initializes the encoder behavior, while clamp enforces numerical limits on values produced during encoding. Together these functions encapsulate the work of scanning a ServerWorld region and producing bounded numeric outputs representing sensory data.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import net.minecraft.entity.Entity;` | import net.minecraft.entity.Entity; |
| `import net.minecraft.entity.mob.HostileEntity;` | import net.minecraft.entity.mob.HostileEntity; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.util.math.BlockPos;` | import net.minecraft.util.math.BlockPos; |
| `import net.minecraft.util.math.Box;` | import net.minecraft.util.math.Box; |

## 📁 Directory

This file is part of the **brain** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Interacts directly with Minecraft server types (ServerWorld, Entity, HostileEntity, BlockPos, Box).
- Separates concerns between encoding logic (encode) and numeric validation/clamping (clamp).
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Provide an entry point (SensoryFrameEncoder) that sets up or represents the sensory frame encoder.
- Collect and encode sensory information from a ServerWorld and its entities via the encode function.
- Apply numeric constraints to produced values using the clamp helper function to ensure outputs stay within expected ranges.


---

## Functions and Classes


### SensoryFrameEncoder

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def SensoryFrameEncoder():
```

#### Description

Constructor for the SensoryFrameEncoder class.

It initializes a new instance of an encoder responsible for converting or preparing sensory frame data for further processing within the system.

#### Complexity

Not analyzed

---



### encode

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def encode(ServerWorld world, Entity mother):
```

#### Description

Encodes a sensory frame using information from the provided ServerWorld and the specified mother Entity.

The method processes the world and entity context to produce the encoded representation used by the SensoryFrameEncoder.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ServerWorld world` | `Unknown` | ✅ | — |
| `Entity mother` | `Unknown` | ✅ | — |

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

Constrains a floating-point input to a predefined acceptable range (i.e., performs a clamp operation) so the returned value lies within the encoder's allowed bounds.

It adjusts the provided value if it falls outside that range and leaves it unchanged if already inside.


The float value after being clamped to the function's allowed range.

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
