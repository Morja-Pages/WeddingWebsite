---
status: accepted
date: 2026-12-13
decision-makers: MoritzRohleder
---

# Use Maven as the build tool of the backend

## Context and Problem Statement

The backend needs a build tool that compiles the code, runs the tests, checks the formatting with Spotless
([ADR-0013](0013-enforce-formatting-with-tools.md)), measures the test coverage, generates the OpenAPI specification
([ADR-0010](0010-generate-api-client-from-openapi.md)) and packages the application as a jar file.

Which build tool is used for the backend?

## Decision Drivers

- The build tool is widespread in professional Java and Spring development, which supports the learning goal of the
  project ([ADR-0002](0002-deliver-spring-boot-and-angular-as-single-image.md)).
- The build is easy to read, as the project serves as the basis for a template of further projects of the
  organization.
- Plugins for all tasks of the build are available.
- The version of the build tool is defined in the repository, so that every contributor and the CI use the same
  version.

## Considered Options

- Maven
- Gradle with the Groovy DSL
- Gradle with the Kotlin DSL

## Decision Outcome

Chosen option: "Maven", because it is the most widespread build tool in professional Spring development, its
declarative build is easy to read and plugins for all tasks of the build are available. The faster builds of Gradle
are not relevant for a project of this size.

- The build is defined in `backend/pom.xml`.
- The Maven Wrapper (`mvnw`) is stored in the repository and defines the version of Maven.

### Consequences

- Good, because the fixed lifecycle results in the same commands in every Maven project.
- Good, because every contributor and the CI use the same version of Maven through the wrapper.
- Bad, because custom build steps require a plugin.
- Bad, because the `pom.xml` is more verbose than a Gradle build script.
- Bad, because builds are usually slower than with Gradle, which supports incremental builds and has a built-in build
  cache.

### Confirmation

The CI builds and tests the backend with `./mvnw verify`.

## Pros and Cons of the Options

### Maven

The build is described declaratively in a `pom.xml` and runs through a fixed lifecycle (e.g. `compile`, `test`,
`package`, `verify`).

- Good, because it is the most widespread build tool in professional Spring development.
- Good, because the declarative build is easy to read.
- Good, because plugins for all tasks of the build are available.
- Bad, because custom build steps require a plugin.
- Bad, because a build cache is not built in and is only available through the Maven Build Cache Extension, so builds
  are usually slower than with Gradle.

### Gradle with the Groovy DSL

The build is described as a script in Groovy (`build.gradle`) with freely definable tasks.

- Good, because builds are fast due to incremental builds, a build cache and the Gradle daemon.
- Good, because custom build steps can be written directly in the build script.
- Good, because it is known to the maintainer from other projects.
- Neutral, because plugins for all tasks of the build are available.
- Bad, because the IDE support is limited, as Groovy is dynamically typed.
- Bad, because a build script with logic is harder to read than a declarative build.

### Gradle with the Kotlin DSL

The build is described as a script in Kotlin (`build.gradle.kts`) with freely definable tasks.

- Good, because builds are fast due to incremental builds, a build cache and the Gradle daemon.
- Good, because the IDE supports the build script with auto-completion, as Kotlin is statically typed.
- Good, because it is the default for new Gradle builds.
- Neutral, because plugins for all tasks of the build are available.
- Bad, because a build script with logic is harder to read than a declarative build.

## More Information

- Maven builds the backend only. The frontend is built with the Angular CLI and npm, and the Dockerfile combines both
  into one container image ([ADR-0002](0002-deliver-spring-boot-and-angular-as-single-image.md)).
- The Java version of the backend is defined in [ADR-0017](0017-use-java-25-lts-for-backend.md).
- [Apache Maven](https://maven.apache.org/), [Maven Wrapper](https://maven.apache.org/tools/wrapper/),
  [Gradle](https://gradle.org/)
