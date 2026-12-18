---
status: proposed
date: 2026-12-18
decision-makers: MoritzRohleder
---

# Use npm as the package manager

## Context and Problem Statement

The Angular frontend and the tools that work on the whole repository (e.g. Prettier, see
[ADR-0020](0020-manage-repository-tools-in-root-package.md)) are JavaScript packages. A package manager installs
them, locks their versions in a lock file and runs the scripts of the project.

Which package manager is used?

## Decision Drivers

- Every contributor and the CI install exactly the same versions of the packages.
- The package manager is supported by the Angular CLI and by Dependabot.
- Setting up the development environment requires as few additional tools as possible.
- The package manager is suitable as a default for the template of further projects of the organization.

## Considered Options

- npm
- pnpm
- Yarn

## Decision Outcome

Chosen option: "npm", because it is installed together with Node.js, is the default of the Angular CLI and meets all
decision drivers. The advantages of pnpm in speed and disk usage are not relevant for a project of this size.

- Every `package.json` has a `package-lock.json` next to it, which is committed.
- The CI installs the packages with `npm ci`, which uses the versions of the lock file exactly.

### Consequences

- Good, because no additional tool has to be installed besides Node.js.
- Good, because npm is the most widespread package manager, so documentation and examples usually use it.
- Bad, because installing the packages is slower and uses more disk space than with pnpm.
- Bad, because packages can use dependencies that are not declared in their `package.json`, as npm installs all
  dependencies into a flat `node_modules` folder.

### Confirmation

The CI installs the packages with `npm ci`. A lock file of another package manager is not committed.

## Pros and Cons of the Options

### npm

The package manager that is installed together with Node.js.

- Good, because it is installed together with Node.js.
- Good, because it is the default of the Angular CLI and supported by Dependabot.
- Neutral, because its speed is sufficient for a project of this size.
- Bad, because undeclared dependencies of packages are not detected.

### pnpm

Stores every package version once on the computer and links it into the projects.

- Good, because installing is fast and uses little disk space.
- Good, because a package can only use the dependencies it declares, which detects missing declarations.
- Neutral, because it is supported by the Angular CLI and by Dependabot.
- Bad, because it has to be installed in addition to Node.js, also in the CI.

### Yarn

An alternative package manager, whose current versions can install packages without a `node_modules` folder
(Plug'n'Play).

- Good, because installing is fast.
- Neutral, because it is supported by the Angular CLI and by Dependabot.
- Bad, because it has to be installed in addition to Node.js, also in the CI.
- Bad, because Plug'n'Play is not supported by every tool, so it is often turned off again.

## More Information

- The version of Node.js, and with it the version of npm, is defined in
  [ADR-0019](0019-use-node-26-lts-for-frontend.md).
- [npm](https://docs.npmjs.com/), [pnpm](https://pnpm.io/), [Yarn](https://yarnpkg.com/)
