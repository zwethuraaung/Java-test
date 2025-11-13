# Java Simple Test Project

This repository contains a very small Java project designed for testing simple refactoring tasks with RepoAI.

The project includes a `UserService` class with a few deliberate code smells, such as:

* A public mutable `users` list
* A single method that performs validation, duplicate checking and persistence
* Returning the internal mutable list directly from `getAllUsers()`

Use this project to experiment with basic refactoring operations such as encapsulation and extracting private helper methods. It builds with Maven and targets Java 17.