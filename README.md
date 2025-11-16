# mini-loop Java Project

A very small Java Maven project designed specifically for testing RepoAI’s refactoring pipeline.  
It contains only one class with a simple loop and one JUnit test, making it perfect for validating:

- RepoAI’s ability to clone the repo  
- Understand and refactor minimal Java code  
- Update or create unit tests  
- Compile and run through Maven  
- Push changes to a new branch  

---

## 📂 Project Structure
```
mini-loop/
pom.xml
src/
main/
java/
com/example/loop/
Main.java
Looper.java
test/
java/
com/example/loop/
LooperTest.java
```


---

## 📝 Looper.java

This file contains a very simple, intentionally “messy” loop that RepoAI is meant to refactor:

```java
public void printNumbers() {
    for (int i = 1; i <= 5; i++) {
        System.out.println("Num: " + i);
    }
}
```

