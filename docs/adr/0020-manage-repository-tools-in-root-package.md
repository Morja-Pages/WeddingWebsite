---
status: accepted
date: 2026-12-18
decision-makers: MoritzRohleder
---

# Manage repository-wide tools in a package of the repository root

## Context and Problem Statement

Prettier formats all files except Java, i.e. also the documentation, the GitHub workflows and other configuration
files outside of the frontend ([ADR-0013](0013-enforce-formatting-with-tools.md)). The pre-commit hook, which is set
up later, works on the whole repository as well. Both tools are JavaScript packages. The Angular application in
`frontend/` has its own `package.json`, which the Angular CLI creates.

Where are the tools installed and configured that work on the whole repository?

## Decision Drivers

- Tools that work on the whole repository are configured in the root, so that their configuration applies to all
  files.
- The frontend remains an independent Angular project, which can be built on its own, e.g. in the Docker build
  ([ADR-0002](0002-deliver-spring-boot-and-angular-as-single-image.md)).
- The structure is easy to understand and suitable for the template of further projects of the organization.

## Considered Options

- Separate `package.json` in the root for the tools
- npm workspaces with the frontend as a workspace
- Tools in the `package.json` of the frontend

## Decision Outcome

Chosen option: "Separate `package.json` in the root for the tools", because the configuration of the tools is located
where they work, and the frontend remains an independent project.

- The `package.json` in the root only contains tools that work on the whole repository, e.g. Prettier. It does not
  contain dependencies of the application.
- The configuration of Prettier is located in the root and applies to all files of the repository. Generated code,
  e.g. the API client ([ADR-0010](0010-generate-api-client-from-openapi.md)), is excluded.
- Tools that only work on the frontend, e.g. ESLint and the test runner, remain in the `package.json` of the frontend.

### Consequences

- Good, because the configuration of Prettier applies to all files, without paths that leave the frontend.
- Good, because the frontend can be built, tested and updated independently of the tools.
- Good, because the tools can be used before the frontend exists, e.g. in a repository created from the template.
- Bad, because the packages have to be installed twice, once in the root and once in the frontend.
- Bad, because there are two lock files, and Dependabot needs an entry for each of them.

### Confirmation

The CI installs the packages of the root and checks the formatting of the whole repository with `prettier --check`.

## Pros and Cons of the Options

### Separate `package.json` in the root for the tools

- Good, because the tools are configured where they work.
- Good, because the frontend remains an independent project.
- Bad, because the packages are installed in two places.

### npm workspaces with the frontend as a workspace

A `package.json` in the root declares the frontend as a workspace. npm installs the packages of the root and of the
frontend together with one lock file.

- Good, because the packages are installed with one command and locked in one lock file.
- Bad, because the frontend can no longer be built on its own, as its lock file is located in the root.
- Bad, because the packages of the frontend are installed in the root, which can cause problems with tools that
  expect them in the folder of the project.

### Tools in the `package.json` of the frontend

- Good, because only one `package.json` exists.
- Bad, because the tools have to be started with paths that leave the frontend, e.g. `prettier --check ..`.
- Bad, because the configuration of Prettier in the frontend does not apply to files outside of the frontend when
  they are formatted by the IDE.
- Bad, because formatting the documentation requires installing the frontend.

## More Information

- The package manager is defined in [ADR-0018](0018-use-npm-as-package-manager.md), the Node.js version in
  [ADR-0019](0019-use-node-26-lts-for-frontend.md).
- The tool for the pre-commit hook is chosen when the hook is set up.
- [npm workspaces](https://docs.npmjs.com/cli/using-npm/workspaces)
