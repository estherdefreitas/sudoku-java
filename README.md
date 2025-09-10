# Sudoku

This project implements a **Sudoku application** in Java with **Swing GUI**.

## Features
- ✅ Create playable puzzles
  - A **Sudoku generator** capable of creating full valid boards.
  - A **solver** that uses backtracking enhanced with **MRV (Minimum Remaining Values)** heuristic.
- ✅ Interactive GUI (Swing).
  - A **Swing-based UI** to play Sudoku e generate new puzzles.

## Project structure

```
sudoku-java/
├─ .git/
├─ build.gradle
├─ settings.gradle
├─ .gitignore
└─ src/
   ├─ main/
   │  └─ java/
   │     └─ com/dio/sudoku/
   │         ├─ Application.java                // launcher
   │         └─ model/
   │            ├─ Difficulty.java
   │            ├─ GameBoard.java
   │            ├─ Generator.java
   │            ├─ Solver.java
   │            ├─ Printer.java
   │            └─ Solver.java
   └─ test/
      └─ java/
         └─ com/dio/sudoku/
             ├─ TestData.java   
             └─ model/
                └─ GameBoard.java
  

```
## Requirements

- **Java 17+**  
- **Gradle** (or Maven, depending on your setup)

  
## References

- [USP — Técnicas de Resolução de Problemas em IA (Capítulo 7)](http://wiki.icmc.usp.br/images/6/62/SCC210Cap7.pdf)  
- [Research Paper — *Heuristic Approaches for Sudoku Solving* (arXiv:2507.09708)](https://arxiv.org/pdf/2507.09708)  

