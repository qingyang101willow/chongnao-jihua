<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/world/MotherRegistry.java", "source_sha": "8a1ac061114d5c7e09f872197a9a84eb30363f48", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T00:50:40Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/world/MotherRegistry.java",
  "source_hash": "313550ed6817798648c4fb78579eefdbe46f109c7d9b5650f9898a3a55329fe4",
  "last_updated": "2026-12-25T00:50:08.264322+00:00",
  "git_sha": "8a1ac061114d5c7e09f872197a9a84eb30363f48",
  "tokens_used": 1983,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import java.util.UUID;",
    "import com.chongnaojihua.ModMain;",
    "import net.minecraft.nbt.NbtCompound;",
    "import net.minecraft.registry.RegistryWrapper;",
    "import net.minecraft.server.MinecraftServer;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.world.PersistentState;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [world](./README.md) > **MotherRegistry.java**

---

# MotherRegistry.java

> **File:** `src/main/java/com/chongnaojihua/world/MotherRegistry.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This source file provides module-level functions that implement a server-side persistent registry for a "mother" concept within the mod. The code integrates with Minecraft's server lifecycle by using PersistentState and ServerWorld types and it handles serialization to and from NBT (NbtCompound). It also makes use of RegistryWrapper and UUID handling, and references the mod main class for access to shared mod state or identifiers.

The three functions exposed at module level are responsible for obtaining the registry instance from a server world context, reconstructing registry state from an NBT compound, and serializing registry state back into NBT. Together they enable storing and restoring the registry across world saves and server restarts while interoperating with Minecraft's registry/serialization APIs.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import java.util.UUID;` | import java.util.UUID; |
| `import com.chongnaojihua.ModMain;` | import com.chongnaojihua.ModMain; |
| `import net.minecraft.nbt.NbtCompound;` | import net.minecraft.nbt.NbtCompound; |
| `import net.minecraft.registry.RegistryWrapper;` | import net.minecraft.registry.RegistryWrapper; |
| `import net.minecraft.server.MinecraftServer;` | import net.minecraft.server.MinecraftServer; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.world.PersistentState;` | import net.minecraft.world.PersistentState; |

## 📁 Directory

This file is part of the **world** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Integrates with Minecraft server persistence using PersistentState and ServerWorld types
- Performs NBT-based serialization/deserialization with NbtCompound
- Uses UUIDs and RegistryWrapper indicating registry-style storage tied to game identities and registries
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Provide a get function to obtain the registry instance tied to a ServerWorld or MinecraftServer context.
- Deserialize registry state from an NbtCompound via fromNbt to reconstruct persisted data such as UUID entries or registry contents.
- Serialize registry state into an NbtCompound via writeNbt so the registry can be saved into the world's persistent data.
- Use RegistryWrapper, PersistentState and Minecraft server types to integrate the registry with the server/world persistence lifecycle.


---

## Functions and Classes


### get

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def get(MinecraftServer server):
```

#### Description

Retrieve the MotherRegistry associated with a given MinecraftServer instance, providing access to the registry tied to that server (likely creating it if necessary).

server is the MinecraftServer whose associated MotherRegistry should be returned; it identifies the server context for the registry.

The MotherRegistry instance that corresponds to the provided MinecraftServer.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `MinecraftServer server` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### fromNbt

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def fromNbt():
```

#### Description

Reads and restores this object's state from NBT (Named Binary Tag) data.

The method reconstructs internal fields and registry entries using serialized NBT information so the object reflects previously saved state.

#### Complexity

Not analyzed

---



### writeNbt

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup):
```

#### Description

Writes registry-related data into the provided NbtCompound using the given registry lookup.

It serializes or records necessary registry information from the RegistryWrapper.WrapperLookup into the NbtCompound for persistence or transfer.


nbt is the target NbtCompound that will be populated with registry data; registryLookup is used to access and resolve registries or entries that should be written into the NBT structure.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `NbtCompound nbt` | `Unknown` | ✅ | — |
| `RegistryWrapper.WrapperLookup registryLookup` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
