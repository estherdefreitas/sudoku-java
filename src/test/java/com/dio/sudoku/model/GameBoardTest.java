package com.dio.sudoku.model;

import com.dio.sudoku.TestData;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class GameBoardTest {

    private GameBoard fromArray(int[][] a) {
        GameBoard board = new GameBoard();
        for (int row = 0; row < GameBoard.size; row++)
            for (int column = 0; column < GameBoard.size; column++)
                board.set(row, column, a[row][column]);
        return board;
    }

    @Test
    void clear_and_copy_should_work() {
        GameBoard b = fromArray(TestData.PUZZLE_EASY);
        GameBoard copy = b.copy();
        assertNotSame(b, copy);
        for (int r=0;r<GameBoard.size;r++) {
            for (int c = 0; c < GameBoard.size; c++) {
                assertEquals(b.get(r, c), copy.get(r, c));
            }
        }
        copy.clear();
        for (int r=0;r<GameBoard.size;r++) {
            for (int c = 0; c < GameBoard.size; c++) {
                assertEquals(0, copy.get(r, c));
            }
        }
    }

    @Test
    void canPlace_should_respect_row_col_and_box_rules() {
        GameBoard board = new GameBoard();
        assertTrue(board.canPlace(0,0,5));
        board.set(0,0,5);

        assertFalse(board.canPlace(0,3,5));
        assertFalse(board.canPlace(3,0,5));
        assertFalse(board.canPlace(1,1,5));
        assertTrue(board.canPlace(0,1,6));
    }

    @Test
    void isValid_should_detect_invalid_board() {
        GameBoard invalid = fromArray(TestData.UNSOLVABLE);
        assertFalse(invalid.isValid(), "Tabuleiro com duplicatas na linha deve ser inválido");
    }

    @Test
    void isValid_should_accept_known_valid_solution() {
        GameBoard solved = fromArray(TestData.SOLUTION_EASY);
        assertTrue(solved.isValid(), "Solução conhecida deve ser válida");
    }
}
