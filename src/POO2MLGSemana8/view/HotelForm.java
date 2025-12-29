package POO2MLGSemana8.view;

import javax.swing.*;
import java.awt.*;

/**
 * <h1>HotelForm</h1>
 * Clase Vista (View) responsable de la Interfaz Gráfica de Usuario (GUI).
 * <p>
 * <b>Responsabilidad:</b> Solo se encarga de "dibujar" la ventana y sus componentes.
 * No sabe qué hacer cuando se presiona un botón (eso es tarea del Controlador).
 * </p>
 */
public class HotelForm extends JFrame {
    
    // Componentes públicos para que el Controlador pueda acceder a ellos.
    // En un diseño más estricto, usaríamos getters, pero esto simplifica el aprendizaje.
    public JTextField idField;
    public JTextField nombreField;
    public JTextField ubicacionField;
    public JTextField habitacionesField;
    public JTextField tarifaField;
    public JTextField observacionField;
    
    // Área donde se mostrará la lista de hoteles (Salida de datos)
    public JTextArea displayArea;
    
    // Botones de acción (Entrada de comandos)
    public JButton btnInsertar;
    public JButton btnConsultar;
    public JButton btnActualizar;
    public JButton btnEliminar;

    /**
     * Constructor: Configura la ventana y ensambla los componentes.
     */
    public HotelForm() {
        // Configuración básica de la ventana principal
        setTitle("Gestión de Hoteles - Sprint 6 (Auto-Increment)");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Termina el programa al cerrar la ventana
        setLayout(new BorderLayout()); // Layout Manager: Divide la ventana en Norte, Sur, Centro, etc.

        // --- PANEL SUPERIOR (Formulario) ---
        // Usamos GridLayout(7, 2) para crear una rejilla de 7 filas y 2 columnas.
        // Formato: [Etiqueta] [Campo de Texto]
        JPanel inputPanel = new JPanel(new GridLayout(7, 2, 5, 5)); // 5px de separación
        
        inputPanel.add(new JLabel("ID Hotel (Auto):"));
        idField = new JTextField();
        // UX (Experiencia de Usuario): Deshabilitamos el ID porque es Auto-Incremental en la BD.
        // El usuario no debe editarlo manualmente.
        idField.setEditable(false); 
        idField.setBackground(Color.LIGHT_GRAY); 
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Nombre:"));
        nombreField = new JTextField();
        inputPanel.add(nombreField);

        inputPanel.add(new JLabel("Ubicación:"));
        ubicacionField = new JTextField();
        inputPanel.add(ubicacionField);

        inputPanel.add(new JLabel("Nº Habitaciones:"));
        habitacionesField = new JTextField();
        inputPanel.add(habitacionesField);

        inputPanel.add(new JLabel("Tarifa (Decimal):"));
        tarifaField = new JTextField();
        inputPanel.add(tarifaField);

        inputPanel.add(new JLabel("Observación:"));
        observacionField = new JTextField();
        inputPanel.add(observacionField);

        // --- PANEL INFERIOR (Botones) ---
        // FlowLayout (por defecto en JPanel) coloca los botones uno al lado del otro.
        JPanel buttonPanel = new JPanel();
        btnInsertar = new JButton("Insertar");
        btnConsultar = new JButton("Consultar");
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Eliminar");

        buttonPanel.add(btnInsertar);
        buttonPanel.add(btnConsultar);
        buttonPanel.add(btnActualizar);
        buttonPanel.add(btnEliminar);

        // --- PANEL CENTRAL (Resultados) ---
        displayArea = new JTextArea();
        displayArea.setEditable(false); // Solo lectura
        // JScrollPane agrega barras de desplazamiento si el texto es muy largo
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Agregar los paneles a la ventana principal
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}