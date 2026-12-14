# Metalastic v1.2.14 Release Notes

This is a maintenance release covering a build/CI fix and a small batch of build-toolchain dependency updates. There are no code or public-API changes.

## 🐛 Build & CI Fixes

- **Resolved `kotlin-dsl` Kotlin version-mismatch warnings** in the `gradle-plugin` module (#178). The module now lets the `kotlin-dsl` plugin provide Kotlin instead of also applying `org.jetbrains.kotlin.jvm` on top of it, clearing the `Unsupported Kotlin plugin version` and `Language version 2.2 is deprecated` warnings.
- **Fixed a Gradle daemon `OutOfMemoryError: Metaspace`** that was failing CI during KSP processing of the test metamodels, by setting `org.gradle.jvmargs` with a larger heap and metaspace in `gradle.properties` (#178).

## 🧰 Dependency Updates

### Build toolchain
- **Dokka** `2.3.0` → `2.3.1` (`org.jetbrains.dokka`) (#174)
- **detekt** `2.0.0-alpha.7` → `2.0.0-alpha.8` (`dev.detekt`) (#176)
- **Gradle Wrapper** `9.9.3` → `9.9.4` (#177)

## ✅ No Breaking Changes

The public API, the generated metamodels, and the Query DSL are unchanged. No source changes are required — this release only affects the project's own build configuration and documentation toolchain.

## 🔗 Links

- **Documentation:** https://ekino.github.io/Metalastic/
- **Maven Central:** https://central.sonatype.com/search?q=g:com.ekino.oss
- **Gradle Plugin Portal:** https://plugins.gradle.org/plugin/com.ekino.oss.metalastic

## ⬆️ Upgrade Guide

### Using Gradle Plugin

```kotlin
plugins {
    id("com.google.devtools.ksp") version "2.3.15"
    id("com.ekino.oss.metalastic") version "1.2.14"
}
```

### Using Manual Dependencies

```kotlin
dependencies {
    implementation("com.ekino.oss:metalastic-core:1.2.14")
    ksp("com.ekino.oss:metalastic-processor:1.2.14")

    // Optional: Query DSL module
    implementation("com.ekino.oss:metalastic-elasticsearch-dsl:1.2.14")
}
```

Then rebuild:

```bash
./gradlew clean build
```

## 🙏 Credits

Thank you for using Metalastic! Report issues at https://github.com/ekino/Metalastic/issues
