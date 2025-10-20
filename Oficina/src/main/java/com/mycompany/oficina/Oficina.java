package com.mycompany.oficina;

import javax.swing.SwingUtilities;

public class Oficina {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}