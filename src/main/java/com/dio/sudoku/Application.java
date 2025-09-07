package com.dio.sudoku;

import com.dio.sudoku.model.*;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Escolha a dificuldade:\n1 - Fácil\n2 - Médio\n3 - Difícil");
        Difficulty difficulty;
        int choice = scanner.nextInt();
        switch (choice) {
            case 1 -> difficulty = Difficulty.EASY;
            case 2 -> difficulty = Difficulty.MEDIUM;
            case 3 -> difficulty = Difficulty.HARD;
            default -> {
                System.out.println("Opção inválida, usando dificuldade FáCIL.");
                difficulty = Difficulty.EASY;
            }
        }
        Generator generator = new Generator(new Solver());
        GameBoard gameBoard = generator.generate(difficulty);
        System.out.println(Printer.pretty(gameBoard));
        GameBoard copy = gameBoard.copy();
        boolean solved = new Solver().solve(copy);
        System.out.println("\n=== Solução ===\n");
        if (solved) {
            System.out.println(Printer.pretty(copy));
        } else {
            System.out.println("Não foi possível resolver (deveria ser raro).\n");
        }


    }
}
