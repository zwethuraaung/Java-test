# Java Simple Library Project

This is a small Java/Maven project for testing RepoAI refactoring behaviour.

It contains a deliberately messy `BookService` with basic library operations:
- Add a book
- Remove a book by title
- List all books

## Code smells in `BookService`

- `public List<Book> books` exposes internal mutable state.
- `addBook(...)` performs validation, duplicate checking, and persistence in one method.
- `getAllBooks()` returns the internal list directly.
- Uses `System.out.println` for error reporting instead of a clearer API.

You can use this project as a simple target for RepoAI refactoring experiments.
