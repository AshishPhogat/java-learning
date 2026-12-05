---
name: existing-method-only
description: 'Use when writing or modifying code. Prevents inventing calls to methods, fields, types, or APIs that do not already exist in the workspace or dependency.'
---

# Existing Method Only

## Rule

- Do not use methods, fields, constructors, types, classes, or APIs that have not been created or confirmed in the current codebase or dependencies.
- If required functionality does not exist yet, explicitly add or define it before calling it, or stop and ask the user about the intended implementation.
- Do not assume method signatures, overloads, package names, or return values.
- Prefer reusing existing public/protected/package-private members that can be verified from workspace code.

## Procedure

1. Identify the symbol that is needed.
2. Search the workspace for that symbol and its current definition.
3. Confirm the exact signature and accessibility.
4. If it exists, use it exactly as defined.
5. If it does not exist, create it intentionally, or explain that it is missing instead of inventing usage.

## Validation

Before finishing, check that every referenced symbol is present in:

- Workspace source code, or
- A confirmed dependency/API already used by the project.

Do not leave calls to speculative or placeholder methods in the implementation.
