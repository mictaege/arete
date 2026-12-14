# Changelog

## 2026.12

- No changes since 2026.11

## 2026.11

- Add `delimiter` attribute to `@Ref` for full `<project><delimiter><value>` ref labels

## 2026.10

- Fix cross-family dependency versions: reference shared version via project.version instead of hardcoded literals (2026.9 POMs pointed at 2026.8)

# Changelog

## 2026.9

- Add `@Ref` and `@Refs` annotations for traceability references
- Add `project` attribute to `@Ref` as grouping key for references
- Clarify `@Ref` url semantics in javadoc and Readme
- Add `StepContext.attach` for per-step file attachments
- Add `NarrativeContext` for dynamic narrative attachments
