# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.2.15] - 2026-12-21

### Changed

- **Dependencies:** KotlinPoet 2.4.0 → 2.5.0 (#181)
- **Dependencies:** KSP 2.3.15 → 2.3.16 (#180)

## [1.2.14] - 2026-12-14

### Fixed

- **Build:** Resolved `kotlin-dsl` Kotlin version-mismatch warnings in the `gradle-plugin` module (#178)
- **Build:** Fixed a Gradle daemon `OutOfMemoryError: Metaspace` failing CI during KSP processing (#178)

### Changed

- **Dependencies:** Dokka 2.3.0 → 2.3.1 (#174)
- **Dependencies:** detekt 2.0.0-alpha.7 → 2.0.0-alpha.8 (#176)
- **Dependencies:** Gradle Wrapper 9.9.3 → 9.9.4 (#177)

## [1.2.13] - 2026-12-07

### Changed

- **Dependencies:** Kotlin 2.4.21 → 2.5.0 (#169)
- **Dependencies:** KSP 2.3.14 → 2.3.15 (#169)
- **Dependencies:** Spotless 8.11.0 → 8.12.0 (#167)
- **Dependencies:** detekt 2.0.0-alpha.6 → 2.0.0-alpha.7 (#171)
- **Dependencies:** Gradle Wrapper 9.9.2 → 9.9.3 (#172)
- **Dependencies:** MockK 1.14.12 → 1.14.13 (#170)

## [1.2.12] - 2026-11-27

### Changed

- **Dependencies:** KSP 2.3.13 → 2.3.14 (#164)
- **Dependencies:** Spotless 8.10.4 → 8.11.0 (#160)
- **Dependencies:** Gradle Wrapper 9.9.0 → 9.9.2 (#163, #165)
- **Dependencies:** kotlin-logging 8.0.4 → 8.0.7 (#162)
- **Dependencies:** MockK 1.14.11 → 1.14.12 (#161)

## [1.2.11] - 2026-11-10

### Fixed

- **Processor:** `Ip_Range` and `Rank_Features` fields now map to their dedicated field classes (#141)
- **Docs:** Keep the API reference out of the sidebar to avoid a SPA 404 (#146)
- **Docs:** Show the latest release tag as the API reference version (#144)
- **Docs:** Override vite to 6.4.3 to clear npm security alerts (#142)

### Added

- **Docs:** Dokka-generated API reference and documented null/empty DSL semantics (#140)

### Changed

- **Dependencies:** Kotlin 2.4.10 → 2.4.21 (#136, #158)
- **Dependencies:** KSP 2.3.11 → 2.3.13 (#136, #158)
- **Dependencies:** KotlinPoet 2.3.0 → 2.4.0 (#137, #158)
- **Dependencies:** Spotless 8.9.0 → 8.10.4 (#132, #138, #149, #152)
- **Dependencies:** Dokka 2.3.0 (#157)
- **Dependencies:** Gradle Plugin Publish 2.1.1 → 2.2.1 (#139)
- **Dependencies:** Gradle Wrapper 9.7.0 → 9.9.0 (#134, #148, #155)
- **Dependencies:** Guava 33.6.0-jre → 33.8.0-jre (#133, #150, #156)
- **Dependencies:** kotlin-compile-testing 0.13.0 → 0.14.0 (#147)
- **Dependencies:** JUnit Jupiter 6.1.2 → 6.1.3 (#131)
- **Dependencies:** PostCSS (docs) 8.5.15 → 8.5.26 (#130)
- **Docs:** Dropped the Gradle plugin from the API reference (#145)
- **CI:** actions/setup-java v5 → v6 (#135)
- **CI:** gradle/actions/setup-gradle v5 → v6 (#143)

## [1.2.10] - 2026-08-10

### Changed

- **Dependencies:** Kotlin 2.4.0 → 2.4.10 (#122, #126)
- **Dependencies:** KSP 2.3.9 → 2.3.11 (#122, #126)
- **Dependencies:** Spotless 8.7.0 → 8.9.0 (#125)
- **Dependencies:** detekt 2.0.0-alpha.5 → 2.0.0-alpha.6 (#128)
- **Dependencies:** Gradle Wrapper 9.6.0 → 9.7.0 (#127)
- **Dependencies:** JUnit Jupiter 6.1.0 → 6.1.2 (#116, #121)
- **CI:** actions/setup-node 6 → 7 (#124)
- **Build:** Dropped the redundant `-Xcontext-parameters` compiler flag (#123)

## [1.2.9] - 2026-06-26

### Changed

- **Dependencies:** Spotless 8.6.0 → 8.7.0 (#109)
- **Dependencies:** detekt 2.0.0-alpha.3 → 2.0.0-alpha.5 (#108, #111)
- **Dependencies:** Gradle Wrapper 9.5.1 → 9.6.0 (#113)
- **Dependencies:** Maven Publish plugin (`com.vanniktech.maven.publish`) 0.36.0 → 0.37.0 (#110)
- **Dependencies:** PostCSS (docs) 8.5.6 → 8.5.15 (#114)
- **CI:** actions/checkout 6 → 7 (#112)

## [1.2.8] - 2026-06-12

### Changed

- **Dependencies:** Kotlin 2.3.21 → 2.4.0 (#106)
- **Dependencies:** KSP 2.3.8 → 2.3.9 (#106)
- **Dependencies:** Spotless 8.5.1 → 8.6.0 (#102)
- **Dependencies:** kotlin-logging-jvm 8.0.02 → 8.0.4 (#100, #104)
- **Dependencies:** kotlin-compile-testing (`dev.zacsweers.kctfork`) 0.12.1 → 0.13.0 (#105)
- **Dependencies:** MockK 1.14.9 → 1.14.11 (#103)
- **Dependencies:** JUnit Jupiter 6.0.3 → 6.1.0 (#99)

## [1.2.7] - 2026-05-22

### Added

- **elasticsearch-dsl:** `Metamodel<out Collection<T>>.containsTerms(Collection<T>)` overload for `T : Enum<T>` — the symmetric counterpart to v1.2.6's `terms(Collection<Enum<T>>)`. Closes the same JVM-erasure gap for collection-field-side enum queries. Mirrored across all three DSL modules (#97).
- **elasticsearch-dsl:** `Metamodel<String>.terms(Collection<String>)` and `Metamodel<out Collection<String>>.containsTerms(Collection<String>)` overloads (plus block variants). `String` is the most common runtime case where the `Collection<FieldValue>` escape hatch was previously the only option. Uses `@JvmName` to dodge the JVM signature clash with `Collection<FieldValue>`.
- **elasticsearch-dsl:** `BoolQueryDsl.minimumShouldMatch(String?)` and `minimumShouldMatch(Int)` — the docs heavily reference this idiom but no DSL surface existed previously.

### Fixed

- **Documentation:** Major sweep across `README.md`, `CLAUDE.md`, `docs/index.md`, and `docs/guide/*.md`. Two background agents probe-compiled every Kotlin snippet against the real API. Fixed `BoolQuery.of { boolQueryDsl { … } }` (~30 occurrences — needs `it.boolQueryDsl`), wrong import package, `wildcard` → `wildCard`, `exist(field)` → `field.exist()`, `multiMatch` / `moreLikeThis` / `shouldAtLeastOneOf` signature mismatches, broken `NestedQuery.of` / `geoDistance` / `mustBeBetween` snippets, `term/terms` on collection fields → `containsTerm/containsTerms`, stale `1.0.1` artifact versions in CLAUDE.md, plugin DSL property `className` → `registryClassName`, dead `PUBLISHING.md` link, and a VitePress anchor slug that broke a cross-reference. The same `BoolQuery.of { boolQueryDsl { … } }` pattern in the kdoc of `BoolQueryDsl.kt` was also fixed (mirrored across the three DSL modules).
- **Documentation:** Added a new "Contains Terms (Collection Field)" subsection to the Query DSL guide — `containsTerms` was previously undocumented despite being a public API.

## [1.2.6] - 2026-05-22

### Added

- **elasticsearch-dsl:** New `Metamodel<T>.terms(Collection<T>)` overload for `T : Enum<T>`. Complements the existing vararg enum overload and the `Collection<FieldValue>` escape hatch. Mirrored across `elasticsearch-dsl`, `-5.5`, and `-5.3`. Uses `@JvmName` to dodge the JVM erasure clash with the `Collection<FieldValue>` overload (#95).

### Changed

- **Dependencies:** KSP 2.3.7 → 2.3.8 (#92)
- **Dependencies:** Gradle Wrapper 9.4.1 → 9.5.1 (#90, #94)
- **Dependencies:** Spotless 8.4.0 → 8.5.1 (#93)
- **Dependencies:** kotlin-logging-jvm 8.0.01 → 8.0.02 (#89)
- **Tests:** Migrated processor unit tests from `tschuchortdev/kotlin-compile-testing` to `dev.zacsweers.kctfork` 0.12.1 (KSP2-native). Three Java-record collecting-phase specs are temporarily skipped at the unit level (still validated end-to-end via the real Gradle KSP2 pipeline) (#91).

### Fixed

- **Documentation:** Several `terms` query snippets in the DSL guide and examples advertised forms that did not compile. Replaced with the actual supported API (typed vararg, or `Collection<FieldValue>` with explicit `FieldValue.of` mapping) and added a new subsection explaining the design intent (#96).

## [1.2.5] - 2026-04-30

### Changed

- **Dependencies:** Kotlin 2.3.20 → 2.3.21
- **Dependencies:** KSP 2.3.6 → 2.3.7
- **Dependencies:** detekt 2.0.0-alpha.2 → 2.0.0-alpha.3

## [1.2.4] - 2026-04-21

### Fixed

- **Java Records:** Record components on `@Document` Java records are now collected as fields. Previously records were detected but the generated `Meta*` class had no fields because KSP2 does not expose record components as properties. The processor now reads `@Field` annotations from the canonical constructor's parameters and pairs them with their accessor functions. Nested record references via `@Field(Object)` and `@Field(Nested)` are also traversed correctly (#84).
- **Interface Getters:** `@MultiField` on an interface getter method is no longer silently ignored (drive-by fix in #84).

### Changed

- **Dependencies:** KotlinPoet 2.2.0 → 2.3.0
- **Dependencies:** Spotless 8.3.0 → 8.4.0
- **Dependencies:** Guava 33.5.0-jre → 33.6.0-jre
- **Dependencies:** Gradle Wrapper 9.4.0 → 9.4.1
- **Dependencies:** Gradle Plugin Publish 2.1.0 → 2.1.1
- **CI:** Added `github-actions` ecosystem to Dependabot; bumped numerous reusable GitHub Actions to current majors.

## [1.2.3] - 2026-03-19

### Fixed

- **Code Quality:** Resolved detekt findings and enforced license headers across the codebase (#66)

### Changed

- **Dependencies:** Kotlin 2.3.10 → 2.3.20
- **Dependencies:** Gradle Wrapper 9.3.1 → 9.4.0
- **Dependencies:** Spotless 8.2.1 → 8.3.0
- **Dependencies:** Gradle Plugin Publish 2.0.0 → 2.1.0
- **Dependencies:** Rollup (docs) 4.53.3 → 4.59.0

## [1.2.2] - 2026-02-27

### Changed

- **Dependencies:** Kotlin 2.3.0 → 2.3.10
- **Dependencies:** KSP 2.3.4 → 2.3.6
- **Dependencies:** Gradle Wrapper 9.3.0 → 9.3.1
- **Dependencies:** detekt 2.0.0-alpha.1 → 2.0.0-alpha.2
- **Dependencies:** Spotless 8.1.0 → 8.2.1
- **Dependencies:** MockK 1.14.7 → 1.14.9
- **Dependencies:** JUnit Jupiter 6.0.2 → 6.0.3
- **Dependencies:** kotlin-logging 7.0.14 → 8.0.01

## [1.2.0] - 2025-12-22

### Changed

- **Dependencies:** Kotlin 2.2.20 → 2.3.0
- **Dependencies:** KSP 2.2.20-2.0.3 → 2.3.4 (new independent versioning)
- **Dependencies:** Spring Data Elasticsearch 6.0.0 → 6.0.1
- **Dependencies:** detekt 1.23.8 → 2.0.0-alpha.1
  - Plugin ID changed from `io.gitlab.arturbosch.detekt` to `dev.detekt`
- **Documentation:** Updated all version references to 1.2.0

## [1.1.0] - 2025-11-24

### Breaking Changes

#### Gradle Plugin API

- **BREAKING:** Renamed `className` property to `registryClassName` in Gradle plugin DSL for clarity
  - `metamodels.className` → `metamodels.registryClassName`
  - Applies to global and source-set specific configuration
  - **Migration:** Simply rename the property in your `build.gradle.kts`

#### KSP Argument Keys

- **BREAKING:** Updated KSP argument keys for manual configuration
  - `metamodels.className` → `metamodels.registryClassName`
  - `metamodels.{sourceSet}.className` → `metamodels.{sourceSet}.registryClassName`
  - **Migration:** Update KSP args if using manual configuration (not Gradle plugin)

### Added

- **Documentation:** Comprehensive configuration guide improvements
  - Added "Understanding What Gets Generated" section
  - Enhanced property documentation with detailed explanations
  - Source set configuration guide
- **Documentation:** Centralized version management using VitePress data loading
  - Single source of truth for all version numbers
  - Easier documentation maintenance
- **Documentation:** Enhanced Query DSL guide
  - Complete StartBound mathematical notation documentation
  - Kotlin range operators (`..` and `..<`) with `fromInclusive()`/`fromExclusive()`
  - Unbounded ranges with null
  - DSL syntax comparison (operator vs classical)
  - Built-in `bool { }` and `nested { }` functions
  - Safety validation and logging documentation
- **Documentation:** New "Understanding Metamodels" guide
  - Core concepts and architecture
  - Type system explanation
  - Generation process details
- **Documentation:** Enhanced Field Types Reference
  - Spring FieldType → Metalastic mapping table
  - Organized by Elasticsearch field categories
- **Documentation:** Simplified README.md (1,689 → 253 lines)
  - Focused landing page directing to docs site
  - Prominent link to documentation site

### Changed

- **Code Quality:** Composed constants in CoreConstants from base components
  - Eliminates string duplication
  - Single source of truth for KSP argument key structure
- **Documentation:** Removed QueryDSL references throughout
  - Use "Models" prefix as alternative example instead
- **Documentation:** Updated all version references to 1.1.0

### Fixed

- **Documentation:** Fixed understanding-metamodels.md example to match actual generated code
  - Removed default value from `fieldType` parameter
  - Added `INDEX_NAME` constant
  - Show explicit `fieldType` in companion object
- **Documentation:** Fixed MultiField documentation to match actual generated code structure

## [1.0.0] - 2025-11-12
### Added
- **metalastic-core**: Core library
- **metalastic-processor**: Annotation processor for compile-time code generation
- **metalastic-gradle-plugin**: Gradle plugin for build integration
- **elasticsearch-dsl-5.0 through 5.5**: DSL modules for Elasticsearch versions 5.0 to 5.5
    - Query builders (boolean, term, match, range)
    - Aggregation support
    - Type-safe DSL API

[Unreleased]: https://github.com/ekino/Metalastic/compare/v1.2.15...HEAD
[1.2.15]: https://github.com/ekino/Metalastic/compare/v1.2.14...v1.2.15
[1.2.14]: https://github.com/ekino/Metalastic/compare/v1.2.13...v1.2.14
[1.2.13]: https://github.com/ekino/Metalastic/compare/v1.2.12...v1.2.13
[1.2.12]: https://github.com/ekino/Metalastic/compare/v1.2.11...v1.2.12
[1.2.11]: https://github.com/ekino/Metalastic/compare/v1.2.10...v1.2.11
[1.2.10]: https://github.com/ekino/Metalastic/compare/v1.2.9...v1.2.10
[1.2.9]: https://github.com/ekino/Metalastic/compare/v1.2.8...v1.2.9
[1.2.8]: https://github.com/ekino/Metalastic/compare/v1.2.7...v1.2.8
[1.2.7]: https://github.com/ekino/Metalastic/compare/v1.2.6...v1.2.7
[1.2.6]: https://github.com/ekino/Metalastic/compare/v1.2.5...v1.2.6
[1.2.5]: https://github.com/ekino/Metalastic/compare/v1.2.4...v1.2.5
[1.2.4]: https://github.com/ekino/Metalastic/compare/v1.2.3...v1.2.4
[1.2.3]: https://github.com/ekino/Metalastic/compare/v1.2.2...v1.2.3
[1.2.2]: https://github.com/ekino/Metalastic/compare/v1.2.1...v1.2.2
[1.2.0]: https://github.com/ekino/Metalastic/compare/v1.1.0...v1.2.0
[1.1.0]: https://github.com/ekino/Metalastic/compare/v1.0.0...v1.1.0
[1.0.0]: https://github.com/ekino/Metalastic/releases/tag/v1.0.0