# Metalastic v1.2.13 Release Notes

This is a maintenance release rolling up a batch of dependency and build-toolchain updates. There are no code or API changes. The most notable update is the Kotlin toolchain bump from `2.4.21` to `2.5.0` — see the note below.

## 🧰 Dependency Updates

### Kotlin & code generation
- **Kotlin** `2.4.21` → `2.5.0` (`org.jetbrains.kotlin.jvm`) (#169)
- **KSP** `2.3.14` → `2.3.15` (`com.google.devtools.ksp`) (#169)

### Build toolchain
- **Spotless** `8.11.0` → `8.12.0` (`com.diffplug.spotless`) (#167)
- **detekt** `2.0.0-alpha.6` → `2.0.0-alpha.7` (`dev.detekt`) (#171)
- **Gradle Wrapper** `9.9.2` → `9.9.3` (#172)

### Tests
- **MockK** `1.14.12` → `1.14.13` (`io.mockk:mockk`) (#170)

## ✅ No Breaking Changes

The public API and the Query DSL are unchanged. No source changes are required.

### ⚠️ Note on the Kotlin bump

Metalastic is now built with Kotlin `2.5.0`. The generated metamodels and the runtime library remain source- and binary-compatible, but the published artifacts now carry Kotlin `2.5.0` metadata. Consumers on an older Kotlin compiler may see a metadata-version warning; building with Kotlin `2.5.0` (or newer) clears it. KSP `2.3.15` additionally raises its own minimum requirements to Gradle `8.13+` and Kotlin Gradle Plugin `2.2.10+`.

## 🔗 Links

- **Documentation:** https://ekino.github.io/Metalastic/
- **Maven Central:** https://central.sonatype.com/search?q=g:com.ekino.oss
- **Gradle Plugin Portal:** https://plugins.gradle.org/plugin/com.ekino.oss.metalastic

## ⬆️ Upgrade Guide

### Using Gradle Plugin

```kotlin
plugins {
    id("com.google.devtools.ksp") version "2.3.15"
    id("com.ekino.oss.metalastic") version "1.2.13"
}
```

### Using Manual Dependencies

```kotlin
dependencies {
    implementation("com.ekino.oss:metalastic-core:1.2.13")
    ksp("com.ekino.oss:metalastic-processor:1.2.13")

    // Optional: Query DSL module
    implementation("com.ekino.oss:metalastic-elasticsearch-dsl:1.2.13")
}
```

Then rebuild:

```bash
./gradlew clean build
```

## 🙏 Credits

Thank you for using Metalastic! Report issues at https://github.com/ekino/Metalastic/issues
