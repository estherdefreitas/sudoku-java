package com.dio.sudoku.model;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class Solver {
    private static final int LIMIT_NONE = Integer.MAX_VALUE;


    public boolean solve(GameBoard board) {
        return solveCount(board, LIMIT_NONE) > 0;
    }

    public int countSolutions(GameBoard board, int limit) {
        return solveCount(board, Math.max(1, limit));
    }

    private int solveCount(GameBoard board, int limit) {

        int[] cell = nextCellMRV(board);

        if (cell == null) {
            return 1;
        }

        int row = cell[0], col = cell[1];
        List<Integer> order = new ArrayList<>(board.candidates(row, col));
        order.sort(Comparator.comparingInt(v -> conflictScore(board, row, col, v)));

        int solutions = 0;
        for (int value : order) {
            if (board.canPlace(row, col, value)) {
                board.set(row, col, value);
                solutions += solveCount(board, limit - solutions);
                if (solutions >= limit) {
                    board.set(row, col, 0);
                    return solutions;
                }
                board.set(row, col, 0);
            }
        }
        return solutions;
    }

    private static int[] nextCellMRV(GameBoard board) {
        int bestRow = -1, bestColumn = -1, bestSize = Integer.MAX_VALUE;
        for (int row = 0; row < GameBoard.size; row++) {
            for (int column = 0; column < GameBoard.size; column++) {
                if (board.isEmpty(row, column)) {
                    int size = board.candidates(row, column).size();
                    if (size == 0) {
                        return new int[]{row, column};
                    }
                    if (size < bestSize) {
                        bestSize = size;
                        bestRow = row;
                        bestColumn = column;
                        if (size == 1) {
                            return new int[]{bestRow, bestColumn};
                        }
                    }
                }
            }
        }
        return bestRow == -1 ? null : new int[]{bestRow, bestColumn};
    }

    private static int conflictScore(GameBoard board, int row, int column, int value) {
        int score = 0;
        for (int col = 0; col < GameBoard.size; col++) {
            if (board.get(row, col) == 0 && !board.canPlace(row, col, value)) {
                score++;
            }
        }
        for (int r = 0; r < GameBoard.size; r++) {
            if (board.get(r, column) == 0 && !board.canPlace(r, column, value)) {
                score++;
            }
        }

        int boardRow = (row / 3) * 3;
        int boardColumn = (column / 3) * 3;

        for (int r = boardRow; r < boardRow + 3; r++) {
            for (int c = boardColumn; c < boardColumn + 3; c++) {
                if (board.get(r, c) == 0 && !board.canPlace(r, c, value)) score++;
            }
        }
        return score;
    }
}
