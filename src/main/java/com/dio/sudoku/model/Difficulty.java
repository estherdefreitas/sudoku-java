package com.dio.sudoku.model;

import java.util.Locale;
import java.util.Optional;

public enum Difficulty {
    EASY(40, 46),
    MEDIUM(46, 52),
    HARD(52, 58);

    private final int minHoles;
    private final int maxHoles;

    Difficulty(int minHoles, int maxHoles) {
        this.minHoles = minHoles;
        this.maxHoles = maxHoles;
    }

    public static Optional<Difficulty> from(String s) {
        try {
            return Optional.of(
                    Difficulty.valueOf(s.toUpperCase(Locale.ROOT))
            );
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public int minHoles() {
        return minHoles;
    }

    public int maxHoles() {
        return maxHoles;
    }
}
