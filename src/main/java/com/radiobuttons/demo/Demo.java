package com.radiobuttons.demo;

import javax.swing.SwingUtilities;

/**
 *
 * @author PC
 */
public class Demo {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RadioButtonDemo frame = new RadioButtonDemo();
            frame.setVisible(true);
        });
    }
}