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

        int targetHoles = randBetween(difficulty.minHoles(), difficulty.maxHoles());
        List<int[]> positions = allPositionsShuffled();

        int holes = 0;
        for (int[] pos : positions) {
            if (holes >= targetHoles) {
                break;
            }
            int r = pos[0], c = pos[1];
            if (puzzle.get(r, c) == 0) {
                continue;
            }

            int old = puzzle.get(r, c);
            puzzle.set(r, c, 0);


            if (!hasUniqueSolution(puzzle)) {
                puzzle.set(r, c, old);
            } else {
                holes ++;
            }
        }
        return puzzle;
    }

    private GameBoard generateFullSolution() {
        GameBoard board = new GameBoard();
        for (int d = 0; d < GameBoard.size; d += 3) {
            fillBlockRandom(board, d, d);
        }

        new Solver().solve(board);
        shuffleBoard(board);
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

    private void shuffleBoard(GameBoard board) {
        int[] map = new int[10];
        List<Integer> digits = new ArrayList<>();
        for (int i = 1; i <= 9; i++) {
            digits.add(i);
        }
        Collections.shuffle(digits, random);
        for (int i = 1; i <= 9; i++) {
            map[i] = digits.get(i - 1);
        }
        for (int row = 0; row < GameBoard.size; row++) {
            for (int column = 0; column < GameBoard.size; column++) {
                int value = board.get(row, column);
                if (value != 0) {
                    board.set(row, column, map[value]);
                }
            }
        }

        for (int band = 0; band < 3; band++) {
            permuteRowsInBand(board, band * 3);
        }

        for (int stack = 0; stack < 3; stack++) {
            permuteColsInStack(board, stack * 3);
        }
    }

    private void permuteRowsInBand(GameBoard board, int startRow) {
        List<Integer> idx = Arrays.asList(0, 1, 2);
        Collections.shuffle(idx, random);
        int[][] tmp = new int[3][GameBoard.size];
        for (int i = 0; i < 3; i++) {
            System.arraycopy(getRow(board, startRow + i), 0, tmp[i], 0, GameBoard.size);
        }
        for (int i = 0; i < 3; i++) {
            setRow(board, startRow + i, tmp[idx.get(i)]);
        }
    }

    private void permuteColsInStack(GameBoard board, int startCol) {
        List<Integer> idx = Arrays.asList(0, 1, 2);
        Collections.shuffle(idx, random);

        int[][] tmp = new int[GameBoard.size][3];
        for (int row = 0; row < GameBoard.size; row++) {
            for (int i = 0; i < 3; i++) {
                tmp[row][i] = board.get(row, startCol + i);
            }
        }
        for (int row = 0; row < GameBoard.size; row++) {
            for (int i = 0; i < 3; i++) {
                board.set(row, startCol + i, tmp[row][idx.get(i)]);
            }
        }
    }

    private int[] getRow(GameBoard board, int row) {
        return Arrays.stream(new int[][]{Arrays.copyOfRange(bCopy(board)[row], 0, GameBoard.size)}).findFirst().get();
    }

    private void setRow(GameBoard board, int row, int[] values) {
        for (int column = 0; column < GameBoard.size; column++) {
            board.set(row, column, values[column]);
        }
    }

    private int[][] bCopy(GameBoard board) {
        int[][] m = new int[GameBoard.size][GameBoard.size];
        for (int row = 0; row < GameBoard.size; row++) {
            for (int column = 0; column < GameBoard.size; column++) {
                m[row][column] = board.get(row, column);
            }
        }
        return m;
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
