package com.dio.sudoku.model;


public class GameBoard {
    private final int[][] board;
    private final int size;
    public GameBoard(int size) {
        this.size = size;
        this.board = new int[size][size];
    }

}
