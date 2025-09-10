package com.dio.sudoku.model;

import java.util.*;

public final class Generator {
    private final Solver solver;
    private final Random random = new Random();

    public Generator(Solver solver) {
        this.solver = solver;
    }

    public GameBoard generate(Difficulty difficulty) {
        GameBoard full = generateFullSolution();
        GameBoard puzzle = full.copy();

        System.out.println(Printer.pretty(full)+"\n"+Printer.pretty(puzzle));



        int targetHoles = randBetween(difficulty.minHoles(), difficulty.maxHoles());
        List<int[]> positions = allPositionsShuffled();

        int holes = 0;
        for (int[] pos : positions) {
            if (holes >= targetHoles) {
                break;
            }
            int row = pos[0], column = pos[1];
            if (puzzle.get(row, column) == 0) {
                continue;
            }

            int old = puzzle.get(row, column);
            puzzle.set(row, column, 0);


            if (!hasUniqueSolution(puzzle)) {
                puzzle.set(row, column, old);
            } else {
                holes++;
            }
        }

        return puzzle;
    }



    private GameBoard generateFullSolution() {
        GameBoard board = new GameBoard();

        for (int d = 0; d < GameBoard.size; d += 3) {
            fillBlockRandom(board, d, d);
        }
        solver.solve(board);

        return board;
    }
    private void fillBlockRandom(GameBoard board, int blockRow, int blockColumn) {
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            nums.add(i);
        }
        Collections.shuffle(nums, random);
        int k = 0;
        for (int row = blockRow; row < blockRow + 3; row++) {
            for (int column = blockColumn; column < blockColumn + 3; column++) {
                board.set(row, column, nums.get(k++));
            }
        }
    }


    private boolean hasUniqueSolution(GameBoard puzzle) {
        GameBoard test = puzzle.copy();
        int count = solver.countSolutions(test, 2);
        return count == 1;
    }

    private List<int[]> allPositionsShuffled() {
        List<int[]> list = new ArrayList<>();
        for (int row = 0; row < GameBoard.size; row++) {
            for (int column = 0; column < GameBoard.size; column++) {
                list.add(new int[]{row, column});
            }
        }
        Collections.shuffle(list, random);
        return list;
    }

    private int randBetween(int a, int b) {
        return a + random.nextInt(Math.max(1, b - a + 1));
    }
}
