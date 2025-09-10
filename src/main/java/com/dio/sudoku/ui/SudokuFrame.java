package com.dio.sudoku.ui;

import com.dio.sudoku.model.*;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public final class SudokuFrame extends JFrame {
    private GameBoard board = new GameBoard();
    private final JTextField[][] boardCells = new JTextField[GameBoard.size][GameBoard.size];


    private final Solver solver = new Solver();
    private final Generator generator = new Generator(solver);
    private final Difficulty difficulty;

    public SudokuFrame(Difficulty difficulty) {
        super("Sudoku");
        this.difficulty = difficulty;

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8,8));

        JPanel grid = buildGrid();
        JPanel controls = buildControls();

        add(grid, BorderLayout.CENTER);
        add(controls, BorderLayout.SOUTH);

        setSize(520, 560);
        newGame();
    }

    private JPanel buildGrid() {
        JPanel panel = new JPanel(new GridLayout(GameBoard.size, GameBoard.size));
        for (int row = 0; row < GameBoard.size; row++) {
            for (int column = 0; column < GameBoard.size; column++) {
                JTextField textField = new JTextField();
                textField.setHorizontalAlignment(JTextField.CENTER);
                textField.setFont(new Font("SansSerif", Font.BOLD, 20));
                textField.setBorder(thickBorder(row, column));
                textField.setDocument(new DigitDocument());
                int rr = row, cc = column;

                textField.addKeyListener(new KeyAdapter() {
                    @Override public void keyReleased(KeyEvent e) {
                        String t = textField.getText().trim();
                        if (t.isEmpty()) {
                            board.set(rr, cc, 0);
                            textField.setForeground(Color.BLUE);
                            textField.setBackground(Color.WHITE);
                            return;
                        }
                        int value = t.charAt(0) - '0';
                        if (value < 1 || value > 9) {
                            textField.setText("");
                            board.set(rr, cc, 0);
                            return;
                        }
                        if (textField.isEditable()) {
                            if (board.canPlace(rr, cc, value)) {
                                board.set(rr, cc, value);
                                textField.setForeground(new Color(0, 128, 0));
                                textField.setBackground(Color.WHITE);
                            } else {
                                board.set(rr, cc, value);
                                textField.setForeground(Color.RED);
                                textField.setBackground(new Color(255, 235, 238));
                            }
                        }
                    }
                });

                boardCells[row][column] = textField;
                panel.add(textField);
            }
        }
        return panel;
    }

    private JPanel buildControls() {
        JButton newGame = new JButton("New game");
        newGame.addActionListener(e -> newGame());

        JPanel p = new JPanel();
        p.add(newGame);
        return p;
    }

    private void newGame() {
        board = generator.generate(difficulty);
        updateGridFromBoard();
    }

    private void updateGridFromBoard() {
        for (int row = 0; row < GameBoard.size; row++) {
            for (int column = 0; column < GameBoard.size; column++) {
                int value = board.get(row, column);
                JTextField tf = boardCells[row][column];
                tf.setText(value == 0 ? "" : String.valueOf(value));
                tf.setEditable(value == 0);
                tf.setForeground(Color.BLACK);
                tf.setBackground(Color.WHITE);
            }
        }
    }


    private static Border thickBorder(int row, int column) {
        int t = (row % 3 == 0) ? 2 : 1;
        int l = (column % 3 == 0) ? 2 : 1;
        int b = (row == 8) ? 2 : ((row % 3 == 2) ? 2 : 1);
        int ri = (column == 8) ? 2 : ((column % 3 == 2) ? 2 : 1);
        return new LineBorder(Color.GRAY, 1) {
            @Override public Insets getBorderInsets(Component c) {
                return new Insets(t, l, b, ri);
            }
        };
    }
}
