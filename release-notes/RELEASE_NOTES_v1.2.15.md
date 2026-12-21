# Metalastic v1.2.15 Release Notes

This is a maintenance release updating the code-generation stack used by the annotation processor (KotlinPoet and KSP). There are no code or public-API changes.

## 🧰 Dependency Updates

### Code generation (shipped with `metalastic-processor`)
- **KotlinPoet** `2.4.0` → `2.5.0` (`com.squareup:kotlinpoet`, `com.squareup:kotlinpoet-ksp`) (#181) — built for Kotlin 2.5.0, with fixes to string literal escaping and KSP type-use annotations. See the [KotlinPoet 2.5.0 release notes](https://github.com/square/kotlinpoet/releases/tag/2.5.0).
- **KSP** `2.3.15` → `2.3.16` (`symbol-processing-api`, `symbol-processing-common-deps`, `com.google.devtools.ksp` plugin) (#180) — faster multi-module builds through processor classloader caching, more robust incremental processing. See the [KSP 2.3.16 release notes](https://github.com/google/ksp/releases/tag/2.3.16).

## ✅ No Breaking Changes

The public API, the generated metamodels, and the Query DSL are unchanged. No source changes are required. Projects can keep KSP 2.3.15 or move to 2.3.16.

## 🔗 Links

- **Documentation:** https://ekino.github.io/Metalastic/
- **Maven Central:** https://central.sonatype.com/search?q=g:com.ekino.oss
- **Gradle Plugin Portal:** https://plugins.gradle.org/plugin/com.ekino.oss.metalastic

## ⬆️ Upgrade Guide

### Using Gradle Plugin

```kotlin
plugins {
    id("com.google.devtools.ksp") version "2.3.16"
    id("com.ekino.oss.metalastic") version "1.2.15"
}
```

### Using Manual Dependencies

```kotlin
dependencies {
    implementation("com.ekino.oss:metalastic-core:1.2.15")
    ksp("com.ekino.oss:metalastic-processor:1.2.15")

    // Optional: Query DSL module
    implementation("com.ekino.oss:metalastic-elasticsearch-dsl:1.2.15")
}
```

Then rebuild:

```bash
./gradlew clean build
```

## 🙏 Credits

Thank you for using Metalastic! Report issues at https://github.com/ekino/Metalastic/issues
