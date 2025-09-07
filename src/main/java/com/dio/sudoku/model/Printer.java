package com.dio.sudoku.model;

public final class Printer {
    private void Printer() {}

    public static String pretty(GameBoard board) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < GameBoard.size; row++) {
            if (row % 3 == 0) {
                sb.append("+=======+=======+=======+\n");
            }
            for (int column = 0; column < GameBoard.size; column++) {
                if (column % 3 == 0) sb.append("|");
                int value = board.get(row, column);
                sb.append(' ').append(value == 0 ? '.' : (char)('0' + value)).append(' ');
            }
            sb.append("|\n");
        }
        sb.append("+=======+=======+=======+\n");
        return sb.toString();
    }
}
