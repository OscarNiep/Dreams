// Inventario.java
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona el inventario de productos
 * Controla el stock y genera alertas cuando es necesario
 */
public class Inventario {
    // Atributo que almacena la lista de productos en inventario
    private List<Producto> listaProductos;

    /**
     * Constructor de la clase Inventario
     * Inicializa la lista de productos vacía
     */
    public Inventario() {
        this.listaProductos = new ArrayList<>();  // Crea una nueva lista vacía
    }

    /**
     * Método para agregar un producto al inventario
     * @param producto Producto a agregar
     */
    public void agregarProducto(Producto producto) {
        listaProductos.add(producto);  // Añade el producto a la lista del inventario
    }

    /**
     * Método para verificar si hay stock suficiente de un producto
     * @param producto Producto a verificar
     * @param cantidad Cantidad requerida
     * @return true si hay stock suficiente, false si no
     */
    public boolean verificarStock(Producto producto, int cantidad) {
        // Compara el stock del producto con la cantidad requerida
        return producto.getStock() >= cantidad;
    }

    /**
     * Método para actualizar el inventario
     * (Placeholder - en una implementación real aquí se guardaría en base de datos)
     */
    public void actualizarInventario() {
        System.out.println("Inventario actualizado.");
    }

    /**
     * Método para generar alertas cuando el stock está bajo
     * @param umbral Cantidad mínima para considerar stock bajo
     */
    public void alertaStockBajo(int umbral) {
        // Recorre todos los productos en el inventario
        for (Producto p : listaProductos) {
            // Verifica si el stock está por debajo del umbral
            if (p.getStock() < umbral) {
                System.out.println("ALERTA: Stock bajo para " + p.getNombre() +
                        " - Stock: " + p.getStock());
            }
        }
    }

    // ========== GETTER ==========

    public List<Producto> getListaProductos() {
        return listaProductos;  // Retorna la lista completa de productos
    }
}