---
status: proposed
date: 2026-12-18
decision-makers: MoritzRohleder
---

# Use Node.js 26 LTS for the frontend

## Context and Problem Statement

Node.js runs the Angular CLI, the package manager and the tools of the repository, e.g. Prettier and ESLint. It is
only needed to develop and build the frontend: the built frontend consists of static files, which are served by the
Spring Boot application ([ADR-0002](0002-deliver-spring-boot-and-angular-as-single-image.md)). Node.js is therefore
not part of the container image.

Up to Node.js 26, a new major version was released every six months, and only the even-numbered versions received
long-term support (LTS). Starting with Node.js 27, a new major version is released once a year, and every version
receives LTS. A version enters LTS about six months after its release and then receives updates for 30 months.

Which Node.js version is used?

## Decision Drivers

- The version receives security updates during the whole development time, especially around the wedding in June
  2027.
- The version is supported by the Angular CLI.
- Every contributor and the CI use the same major version.
- The version is suitable as a default for the template of further projects of the organization.

## Considered Options

- Node.js 22 (LTS)
- Node.js 24 (LTS)
- Node.js 26 (LTS)

## Decision Outcome

Chosen option: "Node.js 26 (LTS)", because it is the newest version with long-term support, receives updates until
April 2029 and is supported by Angular 22.

- The version is defined in a `.nvmrc` file in the root of the repository, which version managers (e.g. nvm) and the
  CI read.
- The `package.json` files declare the supported version in the field `engines`.

### Consequences

- Good, because the tools receive security updates for several years without changing the Node.js version.
- Good, because the version is defined in one file, which is used locally and in the CI.
- Neutral, because Node.js is not part of the container image, so its version does not affect the operation of the
  website.
- Bad, because a new tool may support a new Node.js version later than older versions.

### Confirmation

The CI sets up Node.js with the version from `.nvmrc`.

## Pros and Cons of the Options

### Node.js 22 (LTS)

- Good, because it has been supported by tools for the longest time.
- Bad, because it receives updates only until April 2027, which is before the wedding.

### Node.js 24 (LTS)

- Good, because it receives updates until April 2028.
- Neutral, because it is supported by Angular 22.
- Bad, because it only receives critical fixes since October 2026 (maintenance phase).

### Node.js 26 (LTS)

- Good, because it receives updates until April 2029.
- Good, because it is the newest version with long-term support and receives all fixes until October 2027 (active
  phase).
- Neutral, because it is supported by Angular 22.

## More Information

- The decision is revisited when the next version reaches long-term support (Node.js 27, expected in October 2027).
  An update of the Node.js version is documented in a new record that supersedes this one.
- The package manager is defined in [ADR-0018](0018-use-npm-as-package-manager.md).
- [Node.js release schedule](https://github.com/nodejs/Release#release-schedule),
  [Angular version compatibility](https://angular.dev/reference/versions)
