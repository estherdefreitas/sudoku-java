# sudoku-java


## Project structure

```
sudoku-swing/
├─ .git/
├─ build.gradle
├─ settings.gradle
├─ .gitignore
└─ src/
   ├─ main/
   │  └─ java/
   │     └─ com/dio/sudoku/
   │         ├─ Application.java                // launcher
   │         ├─ ui/
   │         │  └─ SudokuFrame.java    // Swing UI
   │         ├─ model/
   │         │  └─ GameBoard.java
   │         ├─ solver/
   │         │  ├─ BacktrackingSolver.java   // versão inicial
   │         │  └─ DlxSolver.java            // implementação final (DLX)
   │         ├─ generator/
   │         │  └─ SudokuGenerator.java
   │         └─ util/
   │            └─ SudokuPrinter.java
   └─ test/
      └─ java/
         └─ com/dio/sudoku/
             ├─ GameBoardTest.java
             ├─ SolverTest.java
             └─ GeneratorTest.java

```
