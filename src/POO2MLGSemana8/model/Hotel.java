package POO2MLGSemana8.model;

import java.math.BigDecimal;

/**
 * <h1>Hotel</h1>
 * Clase de Entidad (Model) que representa un registro de la tabla 'Hoteles'.
 * <p>
 * <b>Principio POJO (Plain Old Java Object):</b> Esta clase es un contenedor de datos simple.
 * No contiene lógica de conexión a BD ni código de interfaz gráfica.
 * </p>
 */
public class Hotel {
    
    // Atributos privados para garantizar el Encapsulamiento.
    // Solo se pueden modificar a través de los métodos Setters.
    private int id;
    private String nombre;
    private String ubicacion;
    private int numeroDeHabitaciones;
    
    // IMPORTANTE: Usamos BigDecimal para valores monetarios.
    // Los tipos primitivos 'double' o 'float' tienen problemas de precisión decimal
    // (ej: 0.1 + 0.2 puede dar 0.30000000004), lo cual es inaceptable en finanzas.
    private BigDecimal tarifa; 
    
    // Campo añadido en el Sprint 6
    private String observacion;

    /**
     * Constructor vacío.
     * Necesario para cumplir con la especificación JavaBean y útil para frameworks de serialización.
     */
    public Hotel() {
    }

    /**
     * Constructor completo.
     * Facilita la creación de objetos con todos sus datos iniciales.
     * 
     * @param id Identificador único (Primary Key)
     * @param nombre Nombre comercial del hotel
     * @param ubicacion Dirección o ciudad
     * @param numeroDeHabitaciones Capacidad total
     * @param tarifa Precio por noche (BigDecimal)
     * @param observacion Notas adicionales (Sprint 6)
     */
    public Hotel(int id, String nombre, String ubicacion, int numeroDeHabitaciones, BigDecimal tarifa, String observacion) {
        this.id = id;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.numeroDeHabitaciones = numeroDeHabitaciones;
        this.tarifa = tarifa;
        this.observacion = observacion;
    }

    // --- Getters y Setters ---
    // Permiten leer (get) y escribir (set) los valores de forma controlada.

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public int getNumeroDeHabitaciones() { return numeroDeHabitaciones; }
    public void setNumeroDeHabitaciones(int numeroDeHabitaciones) { this.numeroDeHabitaciones = numeroDeHabitaciones; }

    public BigDecimal getTarifa() { return tarifa; }
    public void setTarifa(BigDecimal tarifa) { this.tarifa = tarifa; }

    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    /**
     * Representación en texto del objeto.
     * <p>
     * Este método es crucial en este proyecto porque usamos un JTextArea para listar los hoteles.
     * El formato definido aquí ("Clave: Valor") será usado luego por el Controlador para
     * "leer" los datos cuando el usuario haga clic en una línea.
     * </p>
     */
    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + ", Ubicación: " + ubicacion + 
               ", Habitaciones: " + numeroDeHabitaciones + ", Tarifa: " + tarifa + 
               ", Observación: " + observacion;
    }
}