/*
 * Copyright (c) 2025 ekino (https://www.ekino.com/)
 */
@file:OptIn(ExperimentalCompilerApi::class)

package com.ekino.oss.metalastic.processor

import com.ekino.oss.metalastic.processor.testing.ProcessorTestBuilder
import io.kotest.core.spec.style.ShouldSpec
import io.kotest.matchers.shouldBe
import io.kotest.matchers.string.shouldContain
import io.kotest.matchers.string.shouldNotContain
import org.jetbrains.kotlin.compiler.plugin.ExperimentalCompilerApi

/**
 * Guards against unused imports in generated files, which break static analysis (detekt/checkstyle)
 * in consumer projects.
 */
class GeneratedImportsSpec :
  ShouldSpec(
    {
      val source =
        """
        package com.example.test

        import org.springframework.data.elasticsearch.annotations.Document
        import org.springframework.data.elasticsearch.annotations.Field
        import org.springframework.data.elasticsearch.annotations.FieldType

        class PlainObject(
          @Field(type = FieldType.Keyword) val code: String,
        )

        @Document(indexName = "root_document")
        class RootDocument(
          @Field(type = FieldType.Keyword) val id: String,
          @Field(type = FieldType.Object) val plain: PlainObject,
        )
        """
          .trimIndent()

      should("not import typeOf in generated files that never use it") {
        val result =
          ProcessorTestBuilder.withKotlinSource("RootDocument.kt", source).testBuildingResults()

        val objectFile = result.qClasses.first { it.name == "MetaPlainObject" }.toString()

        objectFile shouldNotContain "typeOf"
      }

      should("import typeOf in generated files that use it") {
        val result =
          ProcessorTestBuilder.withKotlinSource("RootDocument.kt", source).testBuildingResults()

        val documentFile = result.qClasses.first { it.name == "MetaRootDocument" }.toString()

        documentFile shouldContain "import kotlin.reflect.typeOf"
        documentFile.contains("typeOf<") shouldBe true
      }
    },
  )
