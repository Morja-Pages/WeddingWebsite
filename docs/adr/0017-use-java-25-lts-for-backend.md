---
status: proposed
date: 2026-12-13
decision-makers: MoritzRohleder
---

# Use Java 25 LTS for the backend

## Context and Problem Statement

A new Java version is released every six months. Every two years, a release is a long-term support (LTS) version,
which receives updates for several years. A version without long-term support only receives updates until the next
version is released.

Which Java version is used for the backend?

## Decision Drivers

- The backend receives security updates during the whole operating time, especially around the wedding in June 2027.
- The version is supported by Spring Boot and the used libraries.
- The version is suitable as a default for the template of further projects of the organization.

## Considered Options

- Java 21 (LTS)
- Java 25 (LTS)
- Java 27

## Decision Outcome

Chosen option: "Java 25 (LTS)", because it is the newest version with long-term support. Java 27 is expected to
receive updates only until Java 28 is released in March 2027, which is before the wedding.

- The backend is compiled for Java 25, which is defined in `backend/pom.xml`.
- The container image runs the backend with a Java 25 runtime.

### Consequences

- Good, because the backend receives security updates for several years without changing the Java version.
- Good, because the newest language features and improvements of an LTS version can be used.
- Bad, because the language features of Java 26 and 27 cannot be used.

### Confirmation

The CI builds the backend with Java 25.

## Pros and Cons of the Options

### Java 21 (LTS)

- Good, because it receives updates for several years.
- Good, because it has been supported by libraries for the longest time.
- Bad, because the language features and improvements of Java 22 to 25 cannot be used.

### Java 25 (LTS)

- Good, because it receives updates for several years.
- Good, because it is the newest version with long-term support.
- Neutral, because the version is supported by current versions of Spring Boot and the used libraries.

### Java 27

- Good, because it is the newest version and contains the newest language features.
- Bad, because it is expected to receive updates only until March 2027, so the Java version would have to be updated
  shortly before the wedding.

## More Information

- The decision is revisited when the next LTS version is released (Java 29, expected in September 2027). An update
  of the Java version is documented in a new record that supersedes this one.
- The build tool of the backend is defined in [ADR-0016](0016-use-maven-as-build-tool-of-backend.md).
- [JDK release schedule](https://openjdk.org/projects/jdk/)
