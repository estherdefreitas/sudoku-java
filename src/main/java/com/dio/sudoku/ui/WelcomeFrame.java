package com.dio.sudoku.ui;

import com.dio.sudoku.model.Difficulty;

import javax.swing.*;
import java.awt.*;

public class WelcomeFrame extends JFrame {
    public WelcomeFrame() {
        super("Sudoku — Welcome");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(12,12));

        JLabel title = new JLabel("Welcome to Sudoku!", SwingConstants.CENTER);
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(0,1,8,8));
        ButtonGroup group = new ButtonGroup();
        JRadioButton easy = new JRadioButton("Easy");
        JRadioButton medium = new JRadioButton("Medium", true);
        JRadioButton hard = new JRadioButton("Hard");
        group.add(easy); group.add(medium); group.add(hard);
        center.add(new JLabel("Choose difficulty:", SwingConstants.CENTER));
        center.add(easy); center.add(medium); center.add(hard);
        add(center, BorderLayout.CENTER);

        JButton start = new JButton("Begin");
        add(start, BorderLayout.SOUTH);

        start.addActionListener(e -> {
            Difficulty diff = medium.isSelected() ? Difficulty.MEDIUM :
                    easy.isSelected()   ? Difficulty.EASY   :
                            Difficulty.HARD;


            SwingUtilities.invokeLater(() -> {
                SudokuFrame game = new SudokuFrame(diff);
                game.setLocationRelativeTo(null);
                game.setVisible(true);
            });

            dispose();
        });

        setSize(360, 240);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WelcomeFrame().setVisible(true));
    }
}
