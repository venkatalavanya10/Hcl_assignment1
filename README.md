# Java Full Stack Practice Codes

Topic-by-topic code examples and notes covering Core Java, Modern Java (8–21), Git, and SQL/Databases.

## Core Java

1. [jvm-jre-jdk-basics.java](./jvm-jre-jdk-basics.java) — JDK, JRE, JVM and runtime memory info
2. [datatypes-and-operators.java](./datatypes-and-operators.java) — Primitive types, constants, arrays, operators, casting
3. [loops-and-conditions.java](./loops-and-conditions.java) — `if-else`, `switch`, loops, `break`, `continue`
4. [classes-and-objects.java](./classes-and-objects.java) — Classes, constructors, `this`, `super`, encapsulation
5. [inheritance-and-interfaces.java](./inheritance-and-interfaces.java) — Abstract classes, interfaces, overloading, overriding
6. [try-catch-and-exceptions.java](./try-catch-and-exceptions.java) — `try-catch-finally`, `throw` vs `throws`, custom exceptions
7. [list-set-map-collections.java](./list-set-map-collections.java) — `List`, `Set`, `Map`, `Queue`, `Comparable`, `Comparator`, `Iterator`
8. [generics-and-autocloseable.java](./generics-and-autocloseable.java) — Generics, bounded types, wildcards, `try-with-resources`
9. [heap-stack-and-gc.java](./heap-stack-and-gc.java) — Stack vs Heap, GC basics, `StringBuilder`
10. [java-basics-mini-project.java](./java-basics-mini-project.java) — Store inventory checkpoint mini project

## Modern Java (8–21)

11. [lambdas-and-functional-api.java](./lambdas-and-functional-api.java) — Lambdas, `Predicate`, `Function`, `Consumer`, `Supplier`, method references
12. [java-streams-examples.java](./java-streams-examples.java) — Streams, intermediate/terminal operations, `Collectors`, parallel streams
13. [optional-and-localdate.java](./optional-and-localdate.java) — `Optional` patterns and `java.time` API
14. [async-future-and-threads.java](./async-future-and-threads.java) — `Callable`, `Future`, `CompletableFuture`
15. [modern-java-syntax.java](./modern-java-syntax.java) — `var`, switch expressions, text blocks, records, sealed classes, pattern matching
16. [unmodifiable-list-set-demo.java](./part2/unmodifiable-list-set-demo.java) — `List.of()`, `Set.of()`, `List.copyOf()`
17. [unmodifiable-map-demo.java](./part2/unmodifiable-map-demo.java) — `Map.of()`, `Map.ofEntries()`, `Map.copyOf()`
18. [java-string-new-methods.java](./part2/java-string-new-methods.java) — `isBlank()`, `strip()`, `repeat()`, `lines()`, `indent()`, `formatted()`

## Git & Version Control

19. [git-basics-and-branches.md](./part2/git-basics-and-branches.md) — `init`, `clone`, `add`, `commit`, `push`, `pull`, `.gitignore`, SSH setup, branches, `merge`, `rebase`, conflicts

## Databases & SQL

20. [sql-tables-constraints.sql](./part2/sql-tables-constraints.sql) — RDBMS usage, keys, and constraints
21. [sql-table-relationships.sql](./part2/sql-table-relationships.sql) — 1:1, 1:N, and M:N table relationships
22. [sql-normalization-1nf-2nf-3nf.sql](./part2/sql-normalization-1nf-2nf-3nf.sql) — Normalization from 1NF to 3NF
23. [crud-create-and-insert.sql](./part2/crud-create-and-insert.sql) — `CREATE TABLE` and `INSERT INTO`
24. [crud-update-and-delete.sql](./part2/crud-update-and-delete.sql) — `UPDATE` and `DELETE` with `WHERE`
25. [crud-select-where.sql](./part2/crud-select-where.sql) — `SELECT`, `WHERE`, `AND`, `OR`, `NOT`, `ORDER BY`
26. [crud-in-between-like.sql](./part2/crud-in-between-like.sql) — `IN`, `NOT IN`, `BETWEEN`, and `LIKE`
27. [food-delivery-sql-practice.sql](./part2/food-delivery-sql-practice.sql) — Food delivery database practice problem

## How to Run

**Java files:**
```bash
javac jvm-jre-jdk-basics.java
java JvmBasics
```

*(Java 9–21 examples such as `modern-java-syntax.java`, `unmodifiable-list-set-demo.java`, `unmodifiable-map-demo.java`, and `java-string-new-methods.java` require JDK 11+ / 21+.)*

**SQL files:**
Run in MySQL Workbench, MySQL CLI, or any SQL client (`food-delivery-sql-practice.sql` uses MySQL syntax).
