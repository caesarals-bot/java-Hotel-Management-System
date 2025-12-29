package POO2MLGSemana8.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * <h1>DBConnector</h1>
 * Clase de utilidad responsable de gestionar la conexión con la base de datos MySQL.
 * <p>
 * <b>Patrón de Diseño:</b> Separa la configuración de infraestructura del resto de la lógica de negocio.
 * Si la base de datos cambia de IP o contraseña, solo se modifica este archivo.
 * </p>
 */
public class DBConnector {

    // URL de conexión JDBC. Estructura: protocolo:subprotocolo://servidor:puerto/base_de_datos
    // 'localhost' indica que la BD está en la misma máquina (o expuesta por Docker en el puerto local).
    private static final String URL = "jdbc:mysql://localhost:3306/semana7";
    
    // Credenciales de acceso (definidas en docker-compose.yml)
    private static final String USER = "root";
    private static final String PASSWORD = "root_password";

    /**
     * Establece y retorna una conexión activa a la base de datos.
     * 
     * @return Connection Objeto que representa la sesión física con la base de datos.
     * @throws RuntimeException Si no se encuentra el driver o falla la autenticación.
     */
    public static Connection getConnection() {
        try {
            // 1. Carga dinámica del Driver JDBC.
            // Esto asegura que la clase 'com.mysql.cj.jdbc.Driver' esté disponible en el ClassPath.
            // Es un paso crítico: sin el archivo .jar del conector, esto lanzará ClassNotFoundException.
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // 2. Solicita la conexión al DriverManager.
            // El DriverManager busca entre los drivers cargados uno que acepte la URL proporcionada.
            return DriverManager.getConnection(URL, USER, PASSWORD);
            
        } catch (ClassNotFoundException e) {
            // Error de Configuración: Falta la librería .jar
            System.err.println("ERROR CRÍTICO: Driver MySQL no encontrado. Verifica las librerías del proyecto.");
            throw new RuntimeException("Driver JDBC no encontrado", e);
        } catch (SQLException e) {
            // Error Operativo: Base de datos caída, credenciales incorrectas, etc.
            System.err.println("ERROR DE CONEXIÓN: No se pudo conectar a " + URL);
            throw new RuntimeException("Error al conectar con la BD", e);
        }
    }
}