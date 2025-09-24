// Producto.java
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa un producto disponible en la tienda
 * Contiene información básica del producto y métodos para gestionar su stock
 */
public class Producto {
    // Atributos de la clase (encapsulados con private)
    private String id;          // Identificador único del producto
    private String nombre;      // Nombre descriptivo del producto
    private double precio;      // Precio de venta del producto
    private int stock;          // Cantidad disponible en inventario
    private Categoria categoria; // Categoría a la que pertenece el producto

    /**
     * Constructor de la clase Producto
     * @param id Identificador único
     * @param nombre Nombre del producto
     * @param precio Precio de venta
     * @param stock Cantidad inicial en inventario
     * @param categoria Categoría del producto
     */
    public Producto(String id, String nombre, double precio, int stock, Categoria categoria) {
        this.id = id;                   // Asigna el ID recibido al atributo id
        this.nombre = nombre;           // Asigna el nombre recibido al atributo nombre
        this.precio = precio;           // Asigna el precio recibido al atributo precio
        this.stock = stock;             // Asigna el stock recibido al atributo stock
        this.categoria = categoria;     // Asigna la categoría recibida al atributo categoria
    }

    /**
     * Método para mostrar los detalles del producto en consola
     * Muestra ID, nombre, precio y stock actual
     */
    public void mostrarDetalles() {
        System.out.println("ID: " + id + ", Nombre: " + nombre +
                ", Precio: $" + precio + ", Stock: " + stock);
    }

    /**
     * Método para actualizar el stock del producto
     * @param nuevoStock Nueva cantidad de stock a establecer
     */
    public void actualizarStock(int nuevoStock) {
        this.stock = nuevoStock;  // Reemplaza el stock actual con el nuevo valor
    }

    /**
     * Método para reducir el stock cuando se vende el producto
     * @param cantidad Cantidad a reducir del stock
     * @return true si se pudo reducir, false si no hay suficiente stock
     */
    public boolean reducirStock(int cantidad) {
        // Verifica si hay suficiente stock para la cantidad solicitada
        if (cantidad <= stock) {
            stock -= cantidad;  // Resta la cantidad del stock actual
            return true;        // Retorna verdadero indicando éxito
        }
        return false;  // Retorna falso si no hay suficiente stock
    }

    // ========== GETTERS Y SETTERS ==========
    // Métodos para acceder a los atributos privados desde otras clases

    public String getId() {
        return id;  // Retorna el ID del producto
    }

    public String getNombre() {
        return nombre;  // Retorna el nombre del producto
    }

    public double getPrecio() {
        return precio;  // Retorna el precio del producto
    }

    public int getStock() {
        return stock;  // Retorna el stock actual
    }

    public Categoria getCategoria() {
        return categoria;  // Retorna la categoría del producto
    }
}