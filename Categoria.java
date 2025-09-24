// Categoria.java
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa una categoría de productos
 * Agrupa productos relacionados para mejor organización
 */
public class Categoria {
    // Atributos de la clase
    private String idCategoria;     // Identificador único de la categoría
    private String nombre;          // Nombre de la categoría
    private String descripcion;     // Descripción de la categoría
    private List<Producto> productos; // Lista de productos pertenecientes a esta categoría

    /**
     * Constructor de la clase Categoria
     * @param idCategoria ID único de la categoría
     * @param nombre Nombre de la categoría
     * @param descripcion Descripción de la categoría
     */
    public Categoria(String idCategoria, String nombre, String descripcion) {
        this.idCategoria = idCategoria;    // Asigna el ID de categoría
        this.nombre = nombre;              // Asigna el nombre de categoría
        this.descripcion = descripcion;    // Asigna la descripción
        this.productos = new ArrayList<>(); // Inicializa la lista de productos como ArrayList vacío
    }

    /**
     * Método para agregar un producto a esta categoría
     * @param producto Producto a agregar
     */
    public void agregarProducto(Producto producto) {
        productos.add(producto);  // Añade el producto a la lista de productos de la categoría
    }

    /**
     * Método para listar todos los productos de esta categoría
     * Muestra los detalles de cada producto en consola
     */
    public void listarProductos() {
        // Recorre cada producto en la lista usando un bucle for-each
        for (Producto p : productos) {
            p.mostrarDetalles();  // Llama al método mostrarDetalles de cada producto
        }
    }

    // ========== GETTERS ==========

    public String getIdCategoria() {
        return idCategoria;  // Retorna el ID de la categoría
    }

    public String getNombre() {
        return nombre;  // Retorna el nombre de la categoría
    }

    public String getDescripcion() {
        return descripcion;  // Retorna la descripción de la categoría
    }

    public List<Producto> getProductos() {
        return productos;  // Retorna la lista de productos de la categoría
    }
}
