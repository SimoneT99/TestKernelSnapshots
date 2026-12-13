# AGENTS.md

## Code style
- Language: Java 17
- Follow existing conventions in the codebase (records, immutability, naming).
- Do not introduce new external dependencies without asking.

## Package Structure
- `Domain/`: aggregates, entities, value objects, domain events (`ddd-kernel`)
- `UseCases/`: commands, queries, handlers, ports (`hexagonal-kernel`)
- `Infrastructure/`: persistence, external clients, event handling

## Architecture
- **Hexagonal Architecture**: strictly enforce dependency direction (`Infrastructure` -> `UseCases` -> `Domain`). `Domain` must have zero framework/infrastructure imports.
- **DDD**: model core business logic inside `Domain/` using `ddd-kernel` primitives.
- **Commands**: each command must self-validate (e.g., via canonical constructor of `record`) and must NOT wrap or expose domain objects directly (use primitives/DTOs).
- **Queries**: query domain models directly by default. In case of N+1 queries or technical issues, add a note to let a human explore further.
- **Error Handling**: each command and query have it's set of errors (errors are handled by handler), aggregates have a set of errors per aggregate.

## Persistence
- Persistence in this project makes use of a mapping between a snapshot and a Jakarta record via an `IMapping` interface.
- Identifiers follow the same pattern using an `IIdMapping` interface.
- Each aggregate implements a `restore` method to reconstruct the aggregate from a snapshot, and a `buildSnapshot` method to export its current snapshot.
- Jakarta records must not reference domain objects (to avoid coupling and conflicts), whereas snapshots may contain domain objects; record definitions depend on snapshots, not vice versa.
- Place both `restore` and `buildSnapshot` at the end of the aggregate class, preceded by a disclaimer comment or note.