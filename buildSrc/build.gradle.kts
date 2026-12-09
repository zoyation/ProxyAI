plugins {
  `kotlin-dsl`
}

repositories {
  maven { url = uri("https://maven.aliyun.com/repository/public") }
  mavenCentral()
  gradlePluginPortal()
}

dependencies {
  implementation(libs.gradle.intellij.plugin)
  implementation(libs.kotlin.gradle.plugin)
}
