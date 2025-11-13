# RepoAI Refactor Sample (Java)

This is a **minimal Maven Java project** with intentionally messy code, created for testing RepoAI's
refactoring pipeline.

## Structure

- `pom.xml` – Maven build file (Java 17 + JUnit 5)
- `src/main/java/com/example/app/Main.java` – Console app entry point
- `src/main/java/com/example/app/User.java` – Simple user model
- `src/main/java/com/example/app/UserService.java` – **Intentionally messy service** with code smells:
  - God method: `registerUser(...)` does validation, logging, and persistence
  - Duplicated validation logic (`registerUser` vs `unsafeBulkImport`)
  - `public` mutable field `users`
  - Returns internal mutable list directly from `getAllUsers()`
  - Uses `System.out.println` for logging & metrics
  - Null returns instead of `Optional`
  - Mixed concerns: validation, logging, metrics, CSV export all in one class
- `src/test/java/com/example/app/UserServiceTest.java` – a couple of basic tests

## How to run

```bash
mvn clean test
mvn exec:java -Dexec.mainClass="com.example.app.Main"
```

(You may need to add the Maven Exec plugin if you want to run `Main` via Maven, otherwise
just run `Main` from your IDE.)

Use this repository as an input for RepoAI and give it a refactoring prompt (see below).
