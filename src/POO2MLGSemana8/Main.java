package POO2MLGSemana8;

import POO2MLGSemana8.controller.HotelController;
import POO2MLGSemana8.view.HotelForm;

import javax.swing.*;

/**
 * <h1>Main</h1>
 * Punto de entrada de la aplicación.
 */
public class Main {
    public static void main(String[] args) {
        // SwingUtilities.invokeLater asegura que la interfaz gráfica se cree en el
        // "Event Dispatch Thread" (EDT), que es el hilo dedicado a manejar eventos de UI.
        // Esto previene condiciones de carrera y bloqueos en la interfaz.
        SwingUtilities.invokeLater(() -> {
            try {
                // Establece el "Look and Feel" del sistema operativo anfitrión (Windows, Mac, Linux)
                // para que la aplicación no se vea como una app Java antigua (Metal).
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // 1. Instanciación de la Vista
            HotelForm view = new HotelForm();
            
            // 2. Inyección de Dependencias: Pasamos la Vista al Controlador.
            // El controlador toma el mando de la lógica.
            new HotelController(view);
            
            // 3. Hacemos visible la ventana principal.
            view.setVisible(true);
        });
    }
}