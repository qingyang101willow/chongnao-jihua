<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/client/InsectModel.java", "source_sha": "d2204feaebd3b968d603ea394d87e5640f82a2ec", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-24T23:35:45Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/client/InsectModel.java",
  "source_hash": "bbc7d4bf1fa744916325ef718882114b721fda0e9457a83771d9cebdd8a6197f",
  "last_updated": "2026-12-24T23:35:45.016735+00:00",
  "git_sha": "d2204feaebd3b968d603ea394d87e5640f82a2ec",
  "tokens_used": 1929,
  "complexity_score": 1,
  "estimated_review_time_minutes": 5,
  "external_dependencies": [
    "import com.chongnaojihua.ModMain;",
    "import net.minecraft.client.model.ModelData;",
    "import net.minecraft.client.model.ModelPart;",
    "import net.minecraft.client.model.ModelPartBuilder;",
    "import net.minecraft.client.model.ModelPartData;",
    "import net.minecraft.client.model.ModelTransform;",
    "import net.minecraft.client.model.TexturedModelData;",
    "import net.minecraft.client.render.entity.model.EntityModel;",
    "import net.minecraft.client.render.entity.model.EntityModelLayer;",
    "import net.minecraft.entity.Entity;",
    "import net.minecraft.util.Identifier;",
    "import net.minecraft.util.math.MathHelper;"
  ]
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [client](./README.md) > **InsectModel.java**

---

# InsectModel.java

> **File:** `src/main/java/com/chongnaojihua/client/InsectModel.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This Java source defines an entity model for an insect used on the Minecraft client rendering side. It integrates with Minecraft's client model APIs (ModelPart, ModelData, TexturedModelData, EntityModelLayer) to describe the visual parts and geometry of the insect, and exposes a method to produce the textured model data needed to construct the model. The file also provides a routine to update the model's pose/angles based on entity state and animation parameters, using MathHelper for trigonometric calculations.

The code is intended to be used as the client-side model representation for an insect entity: constructing the model parts or their data, supplying a TexturedModelData object for registration/creation, and computing per-frame rotations/angles for rendering animated motion. It depends on the mod's main identifier (ModMain) and the standard Minecraft client model/rendering classes and utilities.

## Dependencies

### External Dependencies

| Module | Usage |
| --- | --- |
| `import com.chongnaojihua.ModMain;` | import com.chongnaojihua.ModMain; |
| `import net.minecraft.client.model.ModelData;` | import net.minecraft.client.model.ModelData; |
| `import net.minecraft.client.model.ModelPart;` | import net.minecraft.client.model.ModelPart; |
| `import net.minecraft.client.model.ModelPartBuilder;` | import net.minecraft.client.model.ModelPartBuilder; |
| `import net.minecraft.client.model.ModelPartData;` | import net.minecraft.client.model.ModelPartData; |
| `import net.minecraft.client.model.ModelTransform;` | import net.minecraft.client.model.ModelTransform; |
| `import net.minecraft.client.model.TexturedModelData;` | import net.minecraft.client.model.TexturedModelData; |
| `import net.minecraft.client.render.entity.model.EntityModel;` | import net.minecraft.client.render.entity.model.EntityModel; |
| `import net.minecraft.client.render.entity.model.EntityModelLayer;` | import net.minecraft.client.render.entity.model.EntityModelLayer; |
| `import net.minecraft.entity.Entity;` | import net.minecraft.entity.Entity; |
| `import net.minecraft.util.Identifier;` | import net.minecraft.util.Identifier; |
| `import net.minecraft.util.math.MathHelper;` | import net.minecraft.util.math.MathHelper; |

## 📁 Directory

This file is part of the **client** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Uses Minecraft client model APIs (ModelData, ModelPart, ModelPartBuilder, TexturedModelData) to define model geometry
- Exposes a static-style factory for textured model data alongside a runtime angle-update method
- Uses MathHelper from Minecraft util for trigonometric and animation calculations
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Provide a constructor or model entry point named InsectModel to create or initialize the insect entity model.
- Generate and return TexturedModelData describing the model geometry and texture mapping via getTexturedModelData.
- Update the model's pose and animation by computing rotation/angle values in setAngles using MathHelper and animation parameters.


---

## Functions and Classes


### InsectModel

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def InsectModel(ModelPart root):
```

#### Description

Constructor that creates and initializes an InsectModel instance using the provided root ModelPart.

It wires up the model's parts (head, body, limbs, etc.) from the given root so the model is ready for use or rendering.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `ModelPart root` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### getTexturedModelData

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getTexturedModelData():
```

#### Description

Creates and provides the textured model data used to define the geometry and texture mapping for the InsectModel.

This function builds or assembles the model parts and their UV mappings so the rendering system can create the final textured model.


Returns the textured model data object that describes the model's geometry and texture coordinates for the insect model.

#### Complexity

Not analyzed

---



### setAngles

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def setAngles():
```

#### Description

Sets the rotation and positional angles for the insect model's parts for rendering or animation.

This method updates internal model part orientations so the insect appears in the correct pose for the current frame or state.

#### Complexity

Not analyzed

---



---

## Navigation

**↑ Parent Directory:** [Go up](./README.md)

---

*This documentation was automatically generated by AI ([Woden DocBot](https://github.com/marketplace/ai-document-creator)) and may contain errors. It is the responsibility of the user to validate the accuracy and completeness of this documentation.*
