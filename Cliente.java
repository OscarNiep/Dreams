// Cliente.java
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un cliente de la tienda
 * Almacena información personal y su historial de compras
 */
public class Cliente {
    // Atributos de la clase
    private String id;                  // Identificador único del cliente
    private String nombre;              // Nombre completo del cliente
    private String email;               // Correo electrónico del cliente
    private String telefono;            // Número de teléfono del cliente
    private List<Venta> historialCompras; // Lista de ventas realizadas por el cliente

    /**
     * Constructor de la clase Cliente
     * @param id ID único del cliente
     * @param nombre Nombre del cliente
     * @param email Correo electrónico
     * @param telefono Número de teléfono
     */
    public Cliente(String id, String nombre, String email, String telefono) {
        this.id = id;                           // Asigna el ID del cliente
        this.nombre = nombre;                   // Asigna el nombre del cliente
        this.email = email;                     // Asigna el email del cliente
        this.telefono = telefono;               // Asigna el teléfono del cliente
        this.historialCompras = new ArrayList<>(); // Inicializa el historial como lista vacía
    }

    /**
     * Método para registrar al cliente en el sistema
     * Muestra un mensaje de confirmación
     */
    public void registrarCliente() {
        System.out.println("Cliente registrado: " + nombre);
    }

    /**
     * Método para actualizar los datos de contacto del cliente
     * @param email Nuevo correo electrónico
     * @param telefono Nuevo número de teléfono
     */
    public void actualizarDatos(String email, String telefono) {
        this.email = email;         // Actualiza el email
        this.telefono = telefono;   // Actualiza el teléfono
    }

    /**
     * Método para mostrar el historial de compras del cliente
     * Genera el ticket de cada venta en el historial
     */
    public void mostrarHistorial() {
        // Recorre cada venta en el historial usando un bucle for-each
        for (Venta v : historialCompras) {
            v.generarTicket();  // Llama al método generarTicket de cada venta
        }
    }

    /**
     * Método para agregar una venta al historial del cliente
     * @param venta Venta a agregar al historial
     */
    public void agregarVenta(Venta venta) {
        historialCompras.add(venta);  // Añade la venta a la lista del historial
    }

    // ========== GETTERS ==========

    public String getId() {
        return id;  // Retorna el ID del cliente
    }

    public String getNombre() {
        return nombre;  // Retorna el nombre del cliente
    }

    public String getEmail() {
        return email;  // Retorna el email del cliente
    }

    public String getTelefono() {
        return telefono;  // Retorna el teléfono del cliente
    }

    public List<Venta> getHistorialCompras() {
        return historialCompras;  // Retorna el historial de compras
    }
}