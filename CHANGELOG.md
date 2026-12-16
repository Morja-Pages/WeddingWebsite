# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/) and this project adheres to
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).
Each category uses a fixed list marker: `+` for Added, `-` for Removed and `*` for all other categories.
See [Contributing](CONTRIBUTING.md#changelog) for details.

## [Unreleased]

### Added
+ Project documentation: README, contributing guidelines, code of conduct, security policy and changelog
+ Context files for AI coding agents (`AGENTS.md`, Copilot and Claude instructions)
+ Code conventions for formatting, license headers, naming, documentation, error handling, backend, frontend,
  database, API, testing, logging and security
+ EditorConfig with the basic editor settings
+ Code owners file
+ Exported repository rulesets for `develop`, `master` and release tags
+ Templates for pull requests, issues (requirement implementation, bug, task) and discussions (problem with the
  website, accessibility barrier, ideas)
+ Git ignore rules for IDE, operating system and local environment files
+ Backend skeleton with Spring Boot 4.2 and Java 25, built with the Maven Wrapper
+ PostgreSQL 18 for local development via Docker Compose and for integration tests via Testcontainers
+ Formatting, import order and license headers of the Java sources are checked by Spotless during the Maven build

### Changed
* Links point to the repository in the `MorjaHome` organization
* Base package `de.morjahome.weddingwebsite`, derived from the domain of the organization
* Contributing guidelines allow `chore/*` branches and branches without an issue

### Removed
- Code of conduct of this repository, as the code of conduct of the `MorjaHome` organization applies

[Unreleased]: https://github.com/MorjaHome/WeddingWebsite/commits/develop
