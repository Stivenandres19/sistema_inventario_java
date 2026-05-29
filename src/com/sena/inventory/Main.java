package com.sena.inventory;

import com.sena.inventory.view.MainView;

import javax.swing.SwingUtilities;

/**
 * Clase principal que arranca la aplicacion.
 */
public class Main {
    public static void main(String[] args) {
        // Ejecuta la interfaz grafica de manera segura en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                MainView view = new MainView();
                view.setVisible(true);
            }
        });
    }
}
