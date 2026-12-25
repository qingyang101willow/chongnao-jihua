<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/world/MotherRegistry.java", "source_sha": "24d0e1adfebe8f4a19a9c362f9b58d09c11b9d9d", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T01:06:10Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/world/MotherRegistry.java",
  "source_hash": "b5781840f49bb292e2cbf230cc57171ef8189ae26845e011bd4bbfee4dfb1454",
  "last_updated": "2026-12-25T01:05:36.989317+00:00",
  "git_sha": "24d0e1adfebe8f4a19a9c362f9b58d09c11b9d9d",
  "tokens_used": 1924,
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

MotherRegistry is a server-side persistent component that provides storage and retrieval for data associated with a Minecraft world. It exposes module-level functions for obtaining the registry instance for a running MinecraftServer, reading registry state from NBT data, and writing its state back to NBT. The implementation integrates with Minecraft's PersistentState mechanism and uses NbtCompound for serialization, and it is aware of server context such as ServerWorld and RegistryWrapper as indicated by its imports.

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

- Uses Minecraft server types (MinecraftServer, ServerWorld) and RegistryWrapper indicating server-scoped state management.
- Follows PersistentState/NBT serialization pattern using NbtCompound for persistence.
- Interacts with UUIDs, suggesting stored entries are identified or keyed by UUID values.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Provide access to the registry instance for a running MinecraftServer via the get function.
- Rebuild registry state from serialized NBT data using the fromNbt function.
- Serialize the current registry state into an NbtCompound with the writeNbt function.
- Integrate with Minecraft server types (MinecraftServer, ServerWorld, RegistryWrapper) and use PersistentState semantics to maintain data across server sessions.


---

## Functions and Classes


### get

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def get(MinecraftServer server):
```

#### Description

Retrieve the MotherRegistry associated with a given MinecraftServer instance.

The function looks up or obtains the registry tied to the provided server context so calling code can access server-specific registry data or services.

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

Loads data from NBT (Named Binary Tag) format to reconstruct or populate the internal state of the MotherRegistry.

The function reads serialized NBT data and applies it to the registry so saved state can be restored at runtime.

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

Serializes registry-related data into the provided NbtCompound, using the given RegistryWrapper.WrapperLookup to resolve and obtain the registries and their entries to be written.

It effectively writes the state or contents of the relevant registries into the supplied NBT compound for persistence or transfer.


nbt is the target NbtCompound that will receive the serialized registry data; registryLookup is used to access the specific registries and their entries that should be written into the NBT structure.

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
