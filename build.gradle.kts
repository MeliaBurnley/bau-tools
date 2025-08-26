plugins {
  kotlin("jvm") version "2.2.0"
  kotlin("plugin.serialization") version "2.2.10"
}

group = "bautools"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
  testImplementation(kotlin("test"))
}

tasks.test {
  useJUnitPlatform()
}

tasks {
  register("getInfo", JavaExec::class) {
    dependsOn("build")
    classpath = sourceSets["main"].runtimeClasspath
    mainClass = "bautools.GetDependencyPrsKt"
    args = mutableListOf(
      providers.gradleProperty("repos").get()
    )
  }
}

kotlin {
  jvmToolchain(22)
}
