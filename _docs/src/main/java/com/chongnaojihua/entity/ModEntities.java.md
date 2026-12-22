<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/entity/ModEntities.java", "source_sha": "d26840f132b5ae945479fb8c022ef3d0dca5c11f", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-22T10:21:56Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/entity/ModEntities.java",
  "source_hash": "f0067d76b843df1d3aafb004cd450f83b5e966655ca2d9532a90ff1b9678b85d",
  "last_updated": "2026-12-22T10:21:34.991544+00:00",
  "git_sha": "d26840f132b5ae945479fb8c022ef3d0dca5c11f",
  "tokens_used": 1354,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import com.chongnaojihua.ModMain;",
    "import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;",
    "import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;",
    "import net.minecraft.entity.EntityDimensions;",
    "import net.minecraft.entity.EntityType;",
    "import net.minecraft.entity.SpawnGroup;",
    "import net.minecraft.registry.Registries;",
    "import net.minecraft.registry.Registry;",
    "import net.minecraft.util.Identifier;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [entity](./README.md) > **ModEntities.java**

---

# ModEntities.java

> **File:** `src/main/java/com/chongnaojihua/entity/ModEntities.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This source file defines module-level functionality to register custom entity types and their default attributes for a Fabric-based Minecraft mod. It imports Fabric API builders and Minecraft registry utilities and exposes two module-level functions: ModEntities and register. The code coordinates creation of EntityType instances (using FabricEntityTypeBuilder and EntityDimensions), registers them with the game Registry via Identifiers, and associates default attribute sets for those entities with the FabricDefaultAttributeRegistry.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.ModMain;` | import com.chongnaojihua.ModMain; |
| `import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;` | import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry; |
| `import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;` | import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder; |
| `import net.minecraft.entity.EntityDimensions;` | import net.minecraft.entity.EntityDimensions; |
| `import net.minecraft.entity.EntityType;` | import net.minecraft.entity.EntityType; |
| `import net.minecraft.entity.SpawnGroup;` | import net.minecraft.entity.SpawnGroup; |
| `import net.minecraft.registry.Registries;` | import net.minecraft.registry.Registries; |
| `import net.minecraft.registry.Registry;` | import net.minecraft.registry.Registry; |
| `import net.minecraft.util.Identifier;` | import net.minecraft.util.Identifier; |

## 📁 Directory

This file is part of the **entity** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Uses Fabric API entity builders (FabricEntityTypeBuilder) to construct EntityType definitions.
- Registers game objects with net.minecraft.registry.Registry and net.minecraft.util.Identifier using the mod's namespace.
- Separates entity type creation and attribute registration into module-level functions for initialization sequencing.
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Create and configure EntityType instances using FabricEntityTypeBuilder and EntityDimensions for custom entities used by the mod.
- Register created EntityType instances with the Minecraft Registry using Identifiers tied to the mod's namespace.
- Register default attribute providers for custom entities through the FabricDefaultAttributeRegistry.
- Provide an entry point (register function) to perform all entity/attribute registrations at mod initialization.


---

## Functions and Classes


### ModEntities

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def ModEntities():
```

#### Description

No-argument constructor for the ModEntities class.

It initializes a new instance of ModEntities.

#### Complexity

Not analyzed

---



### register

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def register():
```

#### Description

Registers all custom entity types used by the mod with the game's entity registry.

This method centralizes entity registration so they are created and available during mod initialization.

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
