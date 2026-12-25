<details><summary>Directory Metadata (for smart change detection)</summary>

```json
{
  "doc_type": "directory_index",
  "directory_path": "_docs/src/main/java/com/chongnaojihua",
  "directory_hash": "c9186a262e4a0fe1e291c822cb347b2c02cf12235bfca6588e0c8a4af80c12a3",
  "file_count": 3,
  "file_hashes": {
    "BroodMotherEggItem.java": "8665c2fa0862c3c2",
    "ModItems.java": "6bde5298cb0231be",
    "ModMain.java": "0b4dfe0ad8d15245"
  }
}
```

</details>

[Documentation Home](../../../../../README.md) > [src](../../../../README.md) > [main](../../../README.md) > [java](../../README.md) > [com](../README.md) > [chongnaojihua](./README.md) > **chongnaojihua**

---

# 📁 chongnaojihua

> **Purpose:** Houses the Java sources that define mod items and the main mod entry point for the 'chongnaojihua' mod, plus organized subpackages implementing agents, blocks, entities, client, world, brain, and system logic.
> 

![Organization: Hierarchical](https://img.shields.io/badge/Organization-Hierarchical-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Subdirectories](#subdirectories)
- [All Files](#all-files)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)

---

## Overview

The src/main/java/com/chongnaojihua directory contains the root-level Java sources that set up and register in-mod items and provide the primary mod initialization point. At the root there are three files: ModMain.java (the main mod entry point which performs initialization when the mod is loaded), ModItems.java (centralizes declaration and registration of mod items), and BroodMotherEggItem.java (a concrete item class integrated with the Minecraft mod environment). These root files are the primary entry points for item registration and mod startup behavior.

This directory also organizes domain-specific code into focused subpackages. The agent/ subdirectory implements agent decision and completion logic for sub-agents; block/ contains custom block implementations and their registration (HiveBlock.java and ModBlocks.java); brain/ houses core agent brain logic including snapshotting, intent/motor representations and a dedicated worker thread for the Mother Brain system; client/ holds client-side initialization and rendering classes (ModClient.java, InsectModel.java, renderer); entity/ defines the various game entities and a registration helper (seven entity classes and registration support); system/ implements saturation management logic; and world/ provides server-side persistent mother registry and runtime spawning support. Together, the root-level item and mod entry files coordinate with these subpackages: items and blocks are declared/registered at root-level helpers while the subpackages provide concrete implementations for runtime behavior, client rendering, entity definitions, system mechanics, and server persistence, forming the mod's core runtime components.


### File Organization

Top-level root provides mod entry and item registration sources; functional areas are split into subpackages (agent, block, brain, client, entity, system, world) that group related implementations and registration helpers. This keeps initialization and declarations at the root while implementation details live in focused subdirectories.

## 📂 Subdirectories

This directory contains the following subdirectories:

### [📁 agent](./agent/README.md)

**Purpose:** Houses agent-related Java classes that decide agent engagement and handle task completion behavior for sub-agents and related agent components.

![Files: 1](https://img.shields.io/badge/Files-1-blue)

---

### [📁 block](./block/README.md)

**Purpose:** Holds source code for custom block definitions and their registration for the mod.

![Files: 2](https://img.shields.io/badge/Files-2-blue)

---

### [📁 brain](./brain/README.md)

**Purpose:** Houses core agent brain logic for snapshotting, intent/motor representations, and a dedicated thread to collect and serve positional and sensory data for the Mother Brain system.

![Files: 8](https://img.shields.io/badge/Files-8-blue)

---

### [📁 client](./client/README.md)

**Purpose:** Contains client-side Java classes responsible for initializing the mod on the Minecraft client and providing the insect entity's model and renderer for client rendering.

![Files: 3](https://img.shields.io/badge/Files-3-blue)

---

### [📁 entity](./entity/README.md)

**Purpose:** Contains Java entity classes and a module-level registration helper that define custom game entities and their attributes for the mod.

![Files: 7](https://img.shields.io/badge/Files-7-blue)

---

### [📁 system](./system/README.md)

**Purpose:** Contains code implementing saturation management behavior and related enums/constants used by the system's saturation logic.

![Files: 1](https://img.shields.io/badge/Files-1-blue)

---

### [📁 world](./world/README.md)

**Purpose:** Contains server-side components that manage persistent 'mother' registry data and runtime spawning of BroodMotherEntity instances on a Minecraft server.

![Files: 2](https://img.shields.io/badge/Files-2-blue)

---
## 📂 All Files

| File | Type |
| --- | --- |
| [BroodMotherEggItem.java](./BroodMotherEggItem.java.md) | 📄 JAVA |
| [ModItems.java](./ModItems.java.md) | 📄 JAVA |
| [ModMain.java](./ModMain.java.md) | 📄 JAVA |

## Dependencies

### External Dependencies

| Dependency | Usage |
| --- | --- |
| `Minecraft mod environment` | Used by root files and subpackages for item/block/entity registration, client rendering, and server-side spawning; BroodMotherEggItem and ModMain explicitly integrate with this environment. |

### Internal Dependencies

| Dependency | Usage |
| --- | --- |
| `subpackages (agent, block, brain, client, entity, system, world)` | Provide implementation details used by the root registration and initialization code; these internal modules are consumed by ModMain and other registration helpers. |

## Architecture Notes

- Initialization and registration entry points are centralized at the root (ModMain and ModItems) while implementation details and domain logic are separated into subpackages to isolate responsibilities (e.g., entity behavior in entity/, client rendering in client/).
- Item and block declarations are separated from runtime implementations: declaration/registration helpers exist at module roots while concrete classes live in focused subdirectories.

---

## Navigation

**↑ Parent Directory:** [Go up](../README.md)
**🔗 Related:** [agent](./agent/README.md) • [block](./block/README.md) • [brain](./brain/README.md) • [client](./client/README.md) • [entity](./entity/README.md)

---

*Generated by Woden Docbot*