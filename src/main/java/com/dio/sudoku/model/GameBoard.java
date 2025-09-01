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

}
