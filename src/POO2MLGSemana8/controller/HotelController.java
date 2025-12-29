package POO2MLGSemana8.controller;

import POO2MLGSemana8.model.Hotel;
import POO2MLGSemana8.service.DBConnector;
import POO2MLGSemana8.view.HotelForm;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.sql.*;

/**
 * <h1>HotelController</h1>
 * Clase Controlador (Controller) que actúa como intermediario entre la Vista y el Modelo/BD.
 * <p>
 * <b>Responsabilidades:</b>
 * 1. Escuchar eventos de la Vista (clics en botones).
 * 2. Validar y procesar datos.
 * 3. Ejecutar operaciones SQL seguras.
 * 4. Actualizar la Vista con los resultados.
 * </p>
 */
public class HotelController {
    private HotelForm view;

    /**
     * Constructor.
     * @param view La instancia de la interfaz gráfica que este controlador gestionará.
     */
    public HotelController(HotelForm view) {
        this.view = view;
        initController(); // Inicializa los "listeners" (escuchas de eventos)
    }

    /**
     * Configura los eventos de los botones y componentes.
     * Usamos expresiones Lambda (e -> ...) para simplificar el código.
     */
    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarHotel());
        view.btnConsultar.addActionListener(e -> listarHoteles());
        view.btnActualizar.addActionListener(e -> actualizarHotel());
        
        // Evento especial: Clic en el área de texto para seleccionar un hotel
        view.displayArea.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) { 
                    seleccionarRegistroDeTexto();
                }
            }
        });
    }

    /**
     * Lógica para identificar qué línea del JTextArea seleccionó el usuario.
     * Esto es necesario porque usamos un JTextArea simple en lugar de una JTable.
     */
    private void seleccionarRegistroDeTexto() {
        try {
            // Obtiene la posición del cursor y calcula la línea correspondiente
            int caretPos = view.displayArea.getCaretPosition();
            int lineNum = view.displayArea.getLineOfOffset(caretPos);
            int start = view.displayArea.getLineStartOffset(lineNum);
            int end = view.displayArea.getLineEndOffset(lineNum);
            
            // Extrae el texto de esa línea
            String text = view.displayArea.getText(start, end - start).trim();
            
            if (!text.isEmpty()) {
                cargarDatosDeLinea(text);
            }
        } catch (BadLocationException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Parsea (analiza) una cadena de texto con formato "Clave: Valor" y rellena el formulario.
     * @param line La línea de texto seleccionada.
     */
    private void cargarDatosDeLinea(String line) {
        try {
            // Divide la línea en partes usando la coma como separador
            String[] parts = line.split(", ");
            if (parts.length >= 5) {
                // Extrae los valores después de ": "
                String id = parts[0].split(": ")[1];
                String nombre = parts[1].split(": ")[1];
                String ubicacion = parts[2].split(": ")[1];
                String habitaciones = parts[3].split(": ")[1];
                String tarifa = parts[4].split(": ")[1];
                
                // Manejo robusto del campo Observación (puede ser nulo o estar vacío)
                String observacion = "";
                if (parts.length > 5 && parts[5].contains(": ")) {
                    String[] obsSplit = parts[5].split(": ");
                    if (obsSplit.length > 1) {
                        observacion = obsSplit[1];
                    }
                    if ("null".equals(observacion)) observacion = "";
                }

                // Rellena los campos de la vista
                view.idField.setText(id);
                view.nombreField.setText(nombre);
                view.ubicacionField.setText(ubicacion);
                view.habitacionesField.setText(habitaciones);
                view.tarifaField.setText(tarifa);
                view.observacionField.setText(observacion);
            }
        } catch (Exception e) {
            System.err.println("Error al parsear línea: " + e.getMessage());
        }
    }

    /**
     * Inserta un nuevo hotel en la base de datos.
     * <p>
     * <b>Seguridad:</b> Usa PreparedStatement para prevenir Inyección SQL.
     * </p>
     */
    private void insertarHotel() {
        try {
            // false = No leemos el ID del formulario (porque es Auto-Increment)
            Hotel hotel = obtenerDatosDeVista(false); 
            
            String sql = "INSERT INTO Hoteles (nombre, ubicacion, numero_de_habitaciones, tarifa, observacion) VALUES (?, ?, ?, ?, ?)";
            
            // Try-with-resources: Cierra la conexión automáticamente al terminar el bloque
            try (Connection conn = DBConnector.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                pstmt.setString(1, hotel.getNombre());
                pstmt.setString(2, hotel.getUbicacion());
                pstmt.setInt(3, hotel.getNumeroDeHabitaciones());
                pstmt.setBigDecimal(4, hotel.getTarifa());
                pstmt.setString(5, hotel.getObservacion());
                
                int affectedRows = pstmt.executeUpdate();
                if (affectedRows > 0) {
                    JOptionPane.showMessageDialog(view, "¡Hotel registrado! El ID fue generado automáticamente.");
                    listarHoteles(); // Refresca la lista
                    limpiarCampos(); // Limpia el formulario
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Error de Formato: Verifica que Habitaciones sea entero y Tarifa decimal.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error SQL: " + ex.getMessage());
        }
    }

    /**
     * Consulta todos los hoteles y los muestra en el área de texto.
     */
    private void listarHoteles() {
        view.displayArea.setText(""); // Limpia el área antes de mostrar nuevos datos
        String sql = "SELECT * FROM Hoteles";
        
        try (Connection conn = DBConnector.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                // Mapeo Relacional-Objeto (ORM manual)
                Hotel hotel = new Hotel(
                    rs.getInt("hotel_id"),
                    rs.getString("nombre"),
                    rs.getString("ubicacion"),
                    rs.getInt("numero_de_habitaciones"),
                    rs.getBigDecimal("tarifa"),
                    rs.getString("observacion")
                );
                view.displayArea.append(hotel.toString() + "\n");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error al consultar: " + ex.getMessage());
        }
    }

    /**
     * Actualiza los datos de un hotel existente.
     */
    private void actualizarHotel() {
        try {
            // true = Necesitamos el ID para saber qué fila actualizar
            Hotel hotel = obtenerDatosDeVista(true);
            
            String sql = "UPDATE Hoteles SET nombre=?, ubicacion=?, numero_de_habitaciones=?, tarifa=?, observacion=? WHERE hotel_id=?";
            
            try (Connection conn = DBConnector.getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {
                
                pstmt.setString(1, hotel.getNombre());
                pstmt.setString(2, hotel.getUbicacion());
                pstmt.setInt(3, hotel.getNumeroDeHabitaciones());
                pstmt.setBigDecimal(4, hotel.getTarifa());
                pstmt.setString(5, hotel.getObservacion());
                pstmt.setInt(6, hotel.getId()); // El ID va en la cláusula WHERE
                
                int affectedRows = pstmt.executeUpdate();
                if (affectedRows > 0) {
                    JOptionPane.showMessageDialog(view, "Hotel actualizado correctamente.");
                    listarHoteles();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(view, "No se encontró el hotel. Selecciona uno de la lista primero.");
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Error: Selecciona un hotel de la lista para obtener su ID.");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(view, "Error SQL: " + ex.getMessage());
        }
    }

    /**
     * Método auxiliar para extraer datos del formulario y crear un objeto Hotel.
     * Evita duplicar código entre insertar y actualizar.
     * 
     * @param incluirId Si es true, lee el campo ID (para updates). Si es false, lo ignora (para inserts).
     * @return Objeto Hotel con los datos de la vista.
     */
    private Hotel obtenerDatosDeVista(boolean incluirId) {
        int id = 0;
        if (incluirId) {
            id = Integer.parseInt(view.idField.getText());
        }
        
        String nombre = view.nombreField.getText();
        String ubicacion = view.ubicacionField.getText();
        int habitaciones = Integer.parseInt(view.habitacionesField.getText());
        BigDecimal tarifa = new BigDecimal(view.tarifaField.getText());
        String observacion = view.observacionField.getText();
        
        return new Hotel(id, nombre, ubicacion, habitaciones, tarifa, observacion);
    }

    private void limpiarCampos() {
        view.idField.setText("");
        view.nombreField.setText("");
        view.ubicacionField.setText("");
        view.habitacionesField.setText("");
        view.tarifaField.setText("");
        view.observacionField.setText("");
    }
}