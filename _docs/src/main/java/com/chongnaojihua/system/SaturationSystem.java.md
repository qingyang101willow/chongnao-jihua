<!-- METADATA: {"source_path": "src/main/java/com/chongnaojihua/system/SaturationSystem.java", "source_sha": "95b619f12e409186bf3104d44fbb632e6bef9372", "extraction_quality": "regex_fallback", "model": "gpt-5-mini", "generated_at": "2026-12-24T10:47:15Z", "doc_type": "file"} -->
<details>
<summary>Documentation Metadata (click to expand)</summary>

```json
{
  "doc_type": "file_overview",
  "file_path": "src/main/java/com/chongnaojihua/system/SaturationSystem.java",
  "source_hash": "0fe20638cf6af3f71474f5121ca41658530b93796959f68d6ad89f303a6c72a9",
  "last_updated": "2026-12-24T10:47:15.935432+00:00",
  "git_sha": "95b619f12e409186bf3104d44fbb632e6bef9372",
  "complexity_score": 2,
  "estimated_review_time_minutes": 5,
  "external_dependencies": []
}
```

</details>

[Documentation Home](../../../../../../README.md) > [src](../../../../../README.md) > [main](../../../../README.md) > [java](../../../README.md) > [com](../../README.md) > [chongnaojihua](../README.md) > [system](./README.md) > **SaturationSystem.java**

---

# SaturationSystem.java

> **File:** `src/main/java/com/chongnaojihua/system/SaturationSystem.java`

![Complexity: Low](https://img.shields.io/badge/Complexity-Low-green) ![Review Time: 5min](https://img.shields.io/badge/Review_Time-5min-blue)

## 📑 Table of Contents


- [Overview](#overview)
- [Dependencies](#dependencies)
- [Architecture Notes](#architecture-notes)
- [Maintenance Notes](#maintenance-notes)
- [Functions and Classes](#functions-and-classes)

---

## Overview

This file implements a saturation management system centered on a set of module-level functions and constants. It exposes functionality to track and modify a numeric saturation value with a defined capacity and decay behavior, supports feeding and reproduction checks, and provides conversion and influence parameters related to food and reproduction mechanics. Utility functions for clamping values and factors are included alongside getters and setters for configurable parameters such as decay rate, relation mode, custom factors, conversion rate, and influence strength.

The module defines two constants for default capacity and a reproduction threshold, and provides functions for ticking the system (applying decay), adding food (feed), consuming eggs, and querying whether reproduction can occur. It also exposes accessors for current saturation, capacity, decay per tick, and relation mode, plus methods to set saturation directly and apply custom factor arrays. Helper functions ensure values remain within valid ranges via clamping operations.

## Dependencies

No dependencies identified.

## 📁 Directory

This file is part of the **system** directory. View the [directory index](./README.md) to see all files in this module.

## Architecture Notes

- Module-level getter and setter functions for mutable configuration (getX / setX pattern)
- Use of constants for key numeric thresholds (DEFAULT_CAPACITY, REPRODUCTION_THRESHOLD)
- Separation of domain operations (tick, feed, consumeEgg, canReproduce) from utility operations (clamp, clampFactor)
- Documentation generated from regex-based extraction for Java; class/function detection is best-effort.

## Maintenance Notes

- Maintain and modify a saturation value with a defined DEFAULT_CAPACITY and per-tick decay via tick, getSaturation, and setSaturation.
- Allow external inputs to change saturation through feed and consumeEgg and to determine eligibility for reproduction using canReproduce compared against REPRODUCTION_THRESHOLD.
- Provide configuration accessors and mutators for decay rate, relation mode, custom factors, food conversion rate, and influence strength.
- Supply utility functions clamp and clampFactor to constrain numeric values and factors to acceptable ranges.


---

## Constants

| Name | Type | Value |
| --- | --- | --- |
| `DEFAULT_CAPACITY` | `float` | `100.0f` |
| `REPRODUCTION_THRESHOLD` | `float` | `25.0f` |



---

## Functions and Classes


### SaturationSystem

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def SaturationSystem():
```

#### Description

Constructor for the SaturationSystem class.

It creates and initializes a new instance of SaturationSystem.

#### Complexity

Not analyzed

---



### SaturationSystem

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def SaturationSystem():
```

#### Description

Constructs a new instance of the SaturationSystem class.

This constructor initializes the SaturationSystem object so it is ready for use within the application.

#### Complexity

Not analyzed

---



### tick

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def tick():
```

#### Description

Advances the saturation system by one tick, performing whatever per-frame or per-step updates the system requires (for example updating internal state, processing entities, or applying saturation-related logic).

This method encapsulates the periodic update logic that should be called regularly to keep the system in sync with the rest of the application.

#### Complexity

Not analyzed

---



### feed

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def feed(float nutrition):
```

#### Description

Applies a given amount of nutritional input to the saturation system, updating its internal state to reflect that nutrition.

This function consumes the provided float value (nutrition) and uses it to modify saturation/hunger-related values within the system.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float nutrition` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### canReproduce

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def canReproduce(EggType eggType):
```

#### Description

Determines whether a given egg type is capable of reproducing.

The function evaluates the reproductive capability associated with the provided EggType and returns the result as a boolean value.


eggType is an EggType value that identifies the kind of egg whose ability to reproduce is being queried.

Returns a boolean: true if the specified egg type can reproduce, false otherwise.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `EggType eggType` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### consumeEgg

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def consumeEgg(EggType eggType):
```

#### Description

Consumes an egg of the specified EggType within the SaturationSystem, performing whatever state changes or effects are associated with consuming that egg.

It is the method to trigger the system's handling of an egg being consumed.


This method does not return a value (void); it performs side effects on the SaturationSystem state.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `EggType eggType` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### getSaturation

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getSaturation():
```

#### Description

Retrieves the current saturation value managed by the SaturationSystem.

This function provides read access to whatever internal saturation metric the system tracks.


Returns the current saturation value (the numeric representation of the system's saturation state).

#### Complexity

Not analyzed

---



### getCapacity

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getCapacity():
```

#### Description

Returns the current capacity of the SaturationSystem.

This accessor retrieves the system's capacity metric without taking any arguments.


The current capacity value of the saturation system, returned using the method's declared return type.

#### Complexity

Not analyzed

---



### getDecayPerTick

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getDecayPerTick():
```

#### Description

Returns the configured decay amount that the SaturationSystem applies on each tick; essentially a getter for the per-tick decay value used by the system.

The numeric decay value applied every tick (the per-tick decay amount).

#### Complexity

Not analyzed

---



### setDecayPerTick

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def setDecayPerTick(float decayPerTick):
```

#### Description

Sets the per-tick decay rate used by the SaturationSystem.

This updates the system's internal decayPerTick value so subsequent ticks will reduce saturation by the provided amount.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float decayPerTick` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### getRelationMode

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getRelationMode():
```

#### Description

Fetches and returns the current relation mode from the SaturationSystem.

It provides read access to whatever internal state represents the system's relation mode.


Returns the current relation mode of the SaturationSystem (the specific type — e.g., an enum or numeric code — is determined by the implementation).

#### Complexity

Not analyzed

---



### setRelationMode

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def setRelationMode(RelationMode relationMode):
```

#### Description

Sets the system's relation mode to the provided RelationMode value.

This method updates the SaturationSystem's internal configuration so it uses the given relation mode for subsequent operations.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `RelationMode relationMode` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### setCustomFactors

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def setCustomFactors(float foodConversionRate, float influenceStrength):
```

#### Description

Sets custom scaling factors used by the SaturationSystem: one that controls how food is converted into whatever internal resource or effect, and another that controls the strength of influence (e.g., how strongly entities or effects propagate).

This allows callers to override default conversion and influence multipliers at runtime.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float foodConversionRate` | `Unknown` | ✅ | — |
| `float influenceStrength` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### getFoodConversionRate

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getFoodConversionRate():
```

#### Description

Retrieves the current food conversion rate used by the SaturationSystem.

This value represents how food intake is converted into some internal metric (e.g., saturation or energy) within the system.

#### Complexity

Not analyzed

---



### getInfluenceStrength

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def getInfluenceStrength():
```

#### Description

Returns the current influence strength used by the SaturationSystem.

This value is used to scale or modulate saturation-related effects within the system.


A numeric value representing the current influence strength (e.g., a float or double) used by the system.

#### Complexity

Not analyzed

---



### setSaturation

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def setSaturation(float saturation):
```

#### Description

Sets the saturation level used by the SaturationSystem.

This method updates the system's internal saturation value to the provided float, affecting subsequent operations that depend on the saturation setting.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float saturation` | `Unknown` | ✅ | — |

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

Constrains the given float value to a predefined allowable range and returns the adjusted value.

It ensures the result does not fall outside the system's clamping bounds.

#### Parameters

| Parameter | Type | Required | Description |
| --- | --- | --- | --- |
| `float value` | `Unknown` | ✅ | — |

#### Complexity

Not analyzed

---



### clampFactor

![Type: Sync](https://img.shields.io/badge/Type-Sync-green)

#### Signature

```java
def clampFactor(float value):
```

#### Description

Ensures a provided factor value falls within the system's allowed range by clamping it to valid bounds.

It is used to sanitize or constrain a floating-point factor before further processing.


Returns the resulting clamped float value (the input adjusted to lie within the allowed factor range).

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
