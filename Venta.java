// Venta.java
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Clase que representa una transacción de venta
 * Gestiona los productos vendidos, el cliente y el cálculo del total
 */
public class Venta {
    // Atributos de la clase
    private String idVenta;          // Identificador único de la venta
    private Date fecha;              // Fecha y hora en que se realizó la venta
    private Cliente cliente;         // Cliente que realizó la compra
    private List<Producto> productos; // Lista de productos incluidos en la venta
    private double total;            // Monto total de la venta

    /**
     * Constructor de la clase Venta
     * @param idVenta ID único de la venta
     * @param cliente Cliente que realiza la compra
     */
    public Venta(String idVenta, Cliente cliente) {
        this.idVenta = idVenta;          // Asigna el ID de venta
        this.fecha = new Date();         // Establece la fecha actual automáticamente
        this.cliente = cliente;          // Asigna el cliente
        this.productos = new ArrayList<>(); // Inicializa la lista de productos vacía
        this.total = 0.0;                // Inicializa el total en 0
    }

    /**
     * Método para agregar un producto a la venta
     * Verifica stock disponible antes de agregar
     * @param producto Producto a agregar
     * @param cantidad Cantidad del producto a agregar
     */
    public void agregarProducto(Producto producto, int cantidad) {
        // Intenta reducir el stock del producto
        if (producto.reducirStock(cantidad)) {
            // Si hay stock suficiente, agrega el producto 'cantidad' veces a la lista
            for (int i = 0; i < cantidad; i++) {
                productos.add(producto);  // Añade el producto a la lista de la venta
            }
            calcularTotal();  // Recalcula el total después de agregar productos
        } else {
            // Si no hay stock suficiente, muestra mensaje de error
            System.out.println("Stock insuficiente para: " + producto.getNombre());
        }
    }

    /**
     * Método para calcular el total de la venta
     * Suma los precios de todos los productos en la lista
     */
    public void calcularTotal() {
        total = 0;  // Reinicia el total a 0
        // Recorre cada producto en la lista de la venta
        for (Producto p : productos) {
            total += p.getPrecio();  // Suma el precio de cada producto al total
        }
    }

    /**
     * Método para procesar la venta
     * Agrega la venta al historial del cliente si hay productos
     * @return true si la venta se procesó exitosamente, false si no hay productos
     */
    public boolean procesarVenta() {
        // Verifica si la venta tiene productos
        if (productos.isEmpty()) {
            System.out.println("No hay productos en la venta.");
            return false;  // Retorna falso si no hay productos
        }
        cliente.agregarVenta(this);  // Agrega esta venta al historial del cliente
        System.out.println("Venta procesada correctamente.");
        return true;  // Retorna verdadero indicando éxito
    }

    /**
     * Método para generar un ticket de venta
     * Muestra todos los detalles de la venta en formato legible
     */
    public void generarTicket() {
        System.out.println("=== Ticket de Venta ===");
        System.out.println("ID Venta: " + idVenta);
        System.out.println("Fecha: " + fecha);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Productos:");
        // Recorre cada producto en la venta
        for (Producto p : productos) {
            System.out.println("- " + p.getNombre() + " $" + p.getPrecio());
        }
        System.out.println("Total: $" + total);
        System.out.println("======================");
    }

    // ========== GETTERS ==========

    public String getIdVenta() {
        return idVenta;  // Retorna el ID de la venta
    }

    public Date getFecha() {
        return fecha;  // Retorna la fecha de la venta
    }

    public Cliente getCliente() {
        return cliente;  // Retorna el cliente de la venta
    }

    public List<Producto> getProductos() {
        return productos;  // Retorna la lista de productos
    }

    public double getTotal() {
        return total;  // Retorna el total de la venta
    }
}