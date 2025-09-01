package com.dio.sudoku.model;


import java.util.Arrays;

public class GameBoard {
    private final int[][] boardCell;
    private final int size;

    public GameBoard(int size) {
        this.size = size;
        this.boardCell = new int[size][size];
    }

    public int get(int row, int column) {
        return boardCell[row][column];
    }

    public void set(int row, int column, int v) {
        boardCell[row][column] = v;
    }

    public boolean isEmpty(int row, int column) {
        return boardCell[row][column] == 0;
    }

    public void clear() {
        for (int r = 0; r < size; r++) {
            Arrays.fill(boardCell[r], 0);
        }
    }

    public boolean canPlace(int row, int col, int value) {
        if (value == 0) return true;

        for (int c = 0; c < 9; c++) if (boardCell[row][c] == value && c != col) {
            return false;
        }

        for (int r = 0; r < 9; r++) if (boardCell[r][col] == value && r != row) {
            return false;
        }

        int br = (row / 3) * 3;
        int bc = (col / 3) * 3;

        for (int r = br; r < br + 3; r++) {
            for (int c = bc; c < bc + 3; c++) {
                if (boardCell[r][c] == value && (r != row || c != col)) {
                    return false;
                }
            }
        }
        return true;
    }
}
