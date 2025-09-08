package com.dio.sudoku.ui;


import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

public class DigitDocument extends PlainDocument {
    @Override public void replace(int offs, int len, String text, AttributeSet a) throws BadLocationException {
        if (text == null) return;
        StringBuilder sb = new StringBuilder(getText(0, getLength()));
        sb.replace(offs, offs + len, text);
        String s = sb.toString().trim();
        if (s.isEmpty() || (s.length() == 1 && s.charAt(0) >= '1' && s.charAt(0) <= '9')) {
            super.replace(offs, len, text, a);
        }
    }
}
