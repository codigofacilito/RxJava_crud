package com.example;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
      SwingUtilities.invokeLater(() -> {
            AppFrame frame = new AppFrame();
            frame.setLocationRelativeTo(null); // Centra la ventana
            frame.setVisible(true);
        });
    }
    
}
