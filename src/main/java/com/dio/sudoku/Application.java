package com.dio.sudoku;

import com.dio.sudoku.ui.WelcomeFrame;

import javax.swing.*;

public class Application {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new WelcomeFrame().setVisible(true);
        });
    }
}
