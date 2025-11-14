# Java Simple Task Project

This repository contains a small Java project intended for simple refactoring practice with RepoAI.

The project defines a `TaskService` that manages a list of `Task` objects. Several intentional code smells are included:

* A public mutable `tasks` list exposes internal state.
* The `addTask` method performs validation, duplicate checks and persistence all at once.
* The service returns the mutable list directly via `getAllTasks()`.

Use this project to experiment with basic refactoring techniques such as encapsulating state, extracting methods and making configuration parameters injectable. It builds with Maven and targets Java 17.