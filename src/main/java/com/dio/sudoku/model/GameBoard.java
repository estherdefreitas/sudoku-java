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

    public boolean canPlace(int row, int column, int value) {
        if (value == 0) {
            return true;
        }

        for (int c = 0; c < 9; c++){
            if (boardCell[row][c] == value && c != column) {
                return false;
            }
        }

        for (int r = 0; r < 9; r++){
            if (boardCell[r][column] == value && r != row) {
                return false;
            }
        }

        int br = (row / 3) * 3;
        int bc = (column / 3) * 3;

        for (int r = br; r < br + 3; r++) {
            for (int c = bc; c < bc + 3; c++) {
                if (boardCell[r][c] == value && (r != row || c != column)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValid() {
        for (int row = 0; row < 9; row++) {
            boolean[] seen = new boolean[10];
            for (int column = 0; column < 9; column++) {
                int value = boardCell[row][column];
                if (value == 0) {
                    continue;
                }
                if (seen[value]){
                    return false;
                }
                seen[value] = true;
            }
        }
        for (int column = 0; column < 9; column++) {
            boolean[] seen = new boolean[10];
            for (int row = 0; row < 9; row++) {
                int value = boardCell[row][column];
                if (value == 0) {
                    continue;
                }
                if (seen[value]) {
                    return false;
                }
                seen[value] = true;
            }
        }
        for (int br = 0; br < 9; br += 3) for (int bc = 0; bc < 9; bc += 3) {
            boolean[] seen = new boolean[10];
            for (int row = br; row < br + 3; row++) {
                for (int column = bc; column < bc + 3; column++) {
                    int value = boardCell[row][column];
                    if (value == 0) {
                        continue;
                    }
                    if (seen[value]) {
                        return false;
                    }
                    seen[value] = true;
                }
            }
        }
        return true;
    }
}
