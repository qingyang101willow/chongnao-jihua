<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/ModMain.java", "source_sha": "83ea5b999d867c1fc8fa3ecda5c1bb1e0d8a2ef8", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-25T01:06:10Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/ModMain.java",
  "source_hash": "b4c786680a2abe782b79162e80c819758016dbe59e4e408b357d2748136fb11b",
  "last_updated": "2026-12-25T01:05:32.259182+00:00",
  "git_sha": "83ea5b999d867c1fc8fa3ecda5c1bb1e0d8a2ef8",
  "tokens_used": 1403,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import com.chongnaojihua.block.ModBlocks;",
    "import com.chongnaojihua.brain.MotherBrainThread;",
    "import com.chongnaojihua.entity.ModEntities;",
    "import net.fabricmc.api.ModInitializer;",
    "import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;",
    "import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;",
    "import net.minecraft.server.command.CommandManager;",
    "import net.minecraft.server.world.ServerWorld;",
    "import net.minecraft.text.Text;",
    "import com.chongnaojihua.world.MotherRegistry;",
    "import com.chongnaojihua.world.MotherSpawner;",
    "import org.slf4j.Logger;",
    "import org.slf4j.LoggerFactory;"
  ]
}
```

</details>

[Documentation Home](../../../../../README.md) > [src](../../../../README.md) > [main](../../../README.md) > [java](../../README.md) > [com](../README.md) > [chongnaojihua](./README.md) > **ModMain.java**

---

# ModMain.java

> **File:** `src/main/java/com/chongnaojihua/ModMain.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This source file defines the mod entry point for the chongnaojihua mod and provides the onInitialize method that the Fabric loader calls when the mod is initialized. The class exposes the module ID (MOD_ID) and a module logger (LOGGER) and uses imports from the Fabric API, Minecraft server command/World types, and the mod's own registries and runtime components. During initialization it wires together the mod's block and entity registries, registers server-side world and command callbacks, and starts the mod's runtime components such as the Mother-related registry, spawner, and brain thread.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.block.ModBlocks;` | import com.chongnaojihua.block.ModBlocks; |
| `import com.chongnaojihua.brain.MotherBrainThread;` | import com.chongnaojihua.brain.MotherBrainThread; |
| `import com.chongnaojihua.entity.ModEntities;` | import com.chongnaojihua.entity.ModEntities; |
| `import net.fabricmc.api.ModInitializer;` | import net.fabricmc.api.ModInitializer; |
| `import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;` | import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback; |
| `import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents;` | import net.fabricmc.fabric.api.event.lifecycle.v1.ServerWorldEvents; |
| `import net.minecraft.server.command.CommandManager;` | import net.minecraft.server.command.CommandManager; |
| `import net.minecraft.server.world.ServerWorld;` | import net.minecraft.server.world.ServerWorld; |
| `import net.minecraft.text.Text;` | import net.minecraft.text.Text; |
| `import com.chongnaojihua.world.MotherRegistry;` | import com.chongnaojihua.world.MotherRegistry; |
| `import com.chongnaojihua.world.MotherSpawner;` | import com.chongnaojihua.world.MotherSpawner; |
| `import org.slf4j.Logger;` | import org.slf4j.Logger; |
| `import org.slf4j.LoggerFactory;` | import org.slf4j.LoggerFactory; |

## 📁 Directory

This file is part of the **chongnaojihua** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Uses Fabric API lifecycle and command registration callbacks (ServerWorldEvents, CommandRegistrationCallback).
- Separates content/registration into dedicated modules (ModBlocks, ModEntities, MotherRegistry, MotherSpawner).
- Exposes a module-level logger and identifier constants (MOD_ID, LOGGER).
- Introduces a dedicated thread-like component for AI/behavior work (MotherBrainThread).
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Provide the mod identifier via the MOD_ID constant and a logger via LOGGER for use during startup and runtime.
- Serve as the Fabric ModInitializer by implementing onInitialize, which sets up the mod at load time.
- Invoke registration and startup of mod subsystems including blocks (ModBlocks) and entities (ModEntities).
- Register server-side event and command callbacks (via ServerWorldEvents and CommandRegistrationCallback/CommandManager) and integrate Mother-related world systems (MotherRegistry and MotherSpawner).
- Start or delegate runtime behavior related to the Mother AI/behavior thread (MotherBrainThread).


---

## Constants

| Name | Type | Value |
| --- | --- | --- |
| `MOD_ID` | `String` | `"chongnaojihua"` |
| `LOGGER` | `Logger` | `LoggerFactory.getLogger(MOD_ID)` |



---

## Functions and Classes


### onInitialize

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def onInitialize():
```

#### Description

This is the module's initialization routine that runs when the application/mod is initialized.

It performs startup setup tasks required for the mod to function (e.g., registering components, configuring state, or hooking into the host environment).

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
