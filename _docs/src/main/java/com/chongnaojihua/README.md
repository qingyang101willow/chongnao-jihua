<details><summary>Directory Metadata (for smart change detection)</summary>

```json
{
  "doc_type": "directory_index",
  "directory_path": "_docs/src/main/java/com/chongnaojihua",
  "directory_hash": "0a8ea88a158ebf12afaf22f4ffa12218f3665702581295496efa5047abe778a9",
  "file_count": 3,
  "file_hashes": {
    "BroodMotherEggItem.java": "8665c2fa0862c3c2",
    "ModItems.java": "6bde5298cb0231be",
    "ModMain.java": "450930a2ff60065a"
  }
}
```

</details>

[Documentation Home](../../../../../README.md) > [src](../../../../README.md) > [main](../../../README.md) > [java](../../README.md) > [com](../README.md) > [chongnaojihua](./README.md) > **chongnaojihua**

---

# 📁 chongnaojihua

> **Purpose:** Contains the core Java sources that define mod items and the mod entry point for the chongnaojihua project, coordinating item definitions and registration used at mod initialization.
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

This directory holds the root-level Java sources that provide item definitions and the primary mod entry point. At the root there are three files: BroodMotherEggItem.java which defines an item class integrated with the Minecraft mod environment, ModItems.java which centralizes declaration and registration of mod items, and ModMain.java which defines the mod entry point and provides the onInitialize method invoked by the Fabric loader when the mod is initialized. These files are focused on item-level behavior and registration tied to the mod lifecycle.

Below the root-level sources, multiple subdirectories organize related functionality: agent/ (agent decision and task-completion logic), block/ (custom block implementations and registration), brain/ (core agent brain, intents, sensory snapshots, and coordinating thread for the mother brain subsystem), client/ (client-side initialization and entity model/renderer code), entity/ (entity class implementations and entity registration), system/ (saturation management logic and enums/constants), and world/ (server-side persistence and spawn management for BroodMother entities). Together, the root item definitions and ModMain entry point integrate with these components: items defined here are registered during initialization and used by entities, blocks, and world systems implemented in the listed subpackages. The structure supports a modular mod where registration and lifecycle entry are centralized while implementation details live in focused subpackages.


### File Organization

Root-level files focus on item definitions and the mod entry point. Feature-specific implementations are grouped into subpackages (agent, block, brain, client, entity, system, world) so that registration and lifecycle code at the root integrates implementations from each focused module.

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

**Purpose:** Contains core Java source files implementing the agent brain, intent and motor command types, sensory snapshots, and a coordinating mother brain thread.

![Files: 8](https://img.shields.io/badge/Files-8-blue)

---

### [📁 client](./client/README.md)

**Purpose:** Contains client-side initialization and the insect entity model and renderer used for client rendering.

![Files: 3](https://img.shields.io/badge/Files-3-blue)

---

### [📁 entity](./entity/README.md)

**Purpose:** Contains Java entity classes and module-level registration code for custom game entities used by the mod.

![Files: 7](https://img.shields.io/badge/Files-7-blue)

---

### [📁 system](./system/README.md)

**Purpose:** Contains saturation management implementation and related enums/constants used by the system's saturation logic.

![Files: 1](https://img.shields.io/badge/Files-1-blue)

---

### [📁 world](./world/README.md)

**Purpose:** Contains server-side world-level components responsible for persistent world data storage and spawn management for BroodMother entities.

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
| `Fabric loader` | ModMain relies on the Fabric loader lifecycle (onInitialize) for mod initialization as indicated in the ModMain.java purpose. |

### Internal Dependencies

| Dependency | Usage |
| --- | --- |
| [subpackages (entity, block, world, etc.)](../subpackages (entity, block, world, etc/).md) | Root files register and integrate items with implementations and registration code found in the listed subdirectories. |

## Architecture Notes

- Centralized initialization: ModMain serves as the single entry point for startup initialization and delegates registration to module-specific registration classes such as ModItems.
- Modular organization: Feature areas (entities, blocks, brain, agent, client, system, world) are separated into subpackages so implementations are isolated from registration and lifecycle code.

---

## Navigation

**↑ Parent Directory:** [Go up](../README.md)
**🔗 Related:** [agent](./agent/README.md) • [block](./block/README.md) • [brain](./brain/README.md) • [client](./client/README.md) • [entity](./entity/README.md)

---

*Generated by Woden Docbot*