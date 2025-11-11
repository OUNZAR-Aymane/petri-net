# Petri Net

A minimal, dependency-free Java implementation of a Petri net (Places, Transitions, weighted Arcs) with two test suites. It demonstrates enabling conditions, firing logic, and safe token accounting.

---

## Overview
- Language: Java (plain JDK; no Maven/Gradle)
- Packages: `main.java` and `test.java`
- Entry points:
  - `test.java.BasicTest` in `petri-net/src/test/java/BasicTest.java` — quick test
  - `test.java.AdvancedTests` in `petri-net/src/test/java/AdvancedTests.java` — more scenarios

## Core concepts:
- `Place`: non-negative token container with `addTokens(int)` / `removeTokens(int)`.
- `Transition`: checks `isEnabled()` and performs `fire()`.
- Arcs (between `Place` and `Transition`):
  - `OutArc` (pre-condition): Place → Transition; consumes `weight` tokens on fire.
  - `InArc` (post-condition): Transition → Place; produces `weight` tokens on fire.
  - `InhibitorArc` (Specialization of `OutArc`): enabled only when source place has 0 tokens; does not consume.
  - `ResetArc` (Specialization of `OutArc`): enabled when source place is non-empty; clears all tokens on fire.

---

## How it works
- Enabling: a transition is enabled iff all its pre-condition arcs allow firing. Implemented in `Transition.isEnabled()`.
- Firing order (`Transition.fire()`):
  1. Validate enabled; throw if not.
  2. Consume across all `OutArc`-type arcs.
  3. Produce across all `InArc`-type arcs.
- Invariants and validation:
  - Arc weights are integers `>= 1`.
  - Places never become negative; invalid operations throw `IllegalArgumentException`.
  - Duplicate arcs with the same direction between the same endpoints are rejected.

---


## Link with the design (UML) and compliance

The final design specifies:

* the classes **Place**, **Transition**, and **Arc** with strictly positive weights (default = 1) and token encapsulation through `addToken` / `removeToken`;
* the method `Transition.isEnabled()` verifying fireability based on the required number of tokens, and `Transition.fire()` performing the simulation step;
* the constraint of **a single arc in the same direction** between a place and a transition;
* the evolution from an initial model using a boolean “direction” field to a **hierarchy** `Arc → InArc / OutArc` in order to avoid scattered conditional logic and facilitate extension.

## Implementation compliance

* **Arc hierarchy**: the implementation provides `InArc` and `OutArc` that redefine activation behavior (token removal/addition); the transition iterates over its arcs without knowing their concrete type → **compliant** with the described object-oriented model.

* **Arc weights**: weights are strictly positive and default to 1; arc-creation overloads without explicit weight apply this default value.

* **Fireability and firing**: `isEnabled()` checks token/weight adequacy on input places before `fire()`; `fire()` then performs the sequence “remove tokens on input arcs → add tokens on output arcs”.

* **Arc uniqueness**: arc creation checks for the absence of duplicates between the same place and transition **in the same direction**.

* **Token encapsulation**: token modification is strictly performed through `Place.addToken(int)` / `removeToken(int)`, preventing negative token counts (exceptions).

## Deviations / extensions compared to the original design

**Additional arc types**:
The implementation introduces `InhibitorArc` (zero-test arc: blocks firing if the source place contains ≥ weight tokens) and `ResetArc` (reset arc: clears all tokens from the source place when firing).
These arc types were mentioned as potential extensions and justify the choice of an extensible arc hierarchy.

**Facade interface**:
`PetriNetInterface` provides methods for creating and removing elements to control how `PetriNet` is used (convenience + invariants).

---


## Getting started
Requirements:
- JDK installed and on PATH (Windows, macOS, or Linux)
- Optional: IntelliJ IDEA or any Java-capable IDE

Option A — IntelliJ IDEA
1) Open the project root `petri-net`.
2) Ensure a JDK is configured (File → Project Structure → SDKs).
3) Run:
   - `test.java.BasicTest` (file `petri-net/src/test/java/BasicTest.java`)
   - `test.java.AdvancedTests` (file `petri-net/src/test/java/AdvancedTests.java`)

Option B — Command line
Windows PowerShell:
```
# Compile to .\out\classes
New-Item -ItemType Directory -Force -Path .\out\classes | Out-Null
javac -d .\out\classes .\petri-net\src\main\java\*.java .\petri-net\src\test\java\*.java

# Run
java -cp .\out\classes test.java.BasicTest
java -cp .\out\classes test.java.AdvancedTests
```
macOS/Linux:
```
mkdir -p out/classes
javac -d out/classes petri-net/src/main/java/*.java petri-net/src/test/java/*.java
java -cp out/classes test.java.BasicTest
java -cp out/classes test.java.AdvancedTests
```

---

## Project structure
```
petri-net/
├─ README.md
├─ out/                       # Build output (created by IDE/commands); safe to delete
├─ petri-net.iml              # IDE project file
├─ petri-net/
│  ├─ petri-net.iml           # Module file
│  └─ src/
│     ├─ main/
│     │  └─ java/              # Engine classes (package main.java)
│     │     ├─ Arc.java
│     │     ├─ InArc.java
│     │     ├─ OutArc.java
│     │     ├─ InhibitorArc.java
│     │     ├─ ResetArc.java
│     │     ├─ PetriNet.java
│     │     ├─ PetriNetInterface.java
│     │     ├─ Place.java
│     │     └─ Transition.java
│     └─ test/
│        └─ java/              # Console-based drivers (package test.java)
│           ├─ AdvancedTests.java  # class test.java.AdvancedTests (with main)
│           └─ BasicTest.java      # class test.java.BasicTest (with main)
```

---

## Notes
- `PetriNet` implements `PetriNetInterface` and provides factory methods for nodes and arcs (default weight 1 overloads included).
- Removing a place/transition first detaches incident arcs to avoid concurrent modification.
- Exceptions: `IllegalArgumentException` for invalid inputs, `IllegalStateException` for firing when not enabled.

