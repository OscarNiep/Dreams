// Main.java

/**
 * Clase principal que contiene el método main
 * Se encarga de probar el sistema creando instancias y simulando operaciones
 */
public class Main {
    /**
     * Método principal - punto de entrada del programa
     * @param args Argumentos de línea de comandos (no usados)
     */
    public static void main(String[] args) {
        // ========== CREACIÓN DE CATEGORÍAS ==========
        System.out.println("=== Creando categorías ===");
        // Crea una categoría para productos electrónicos
        Categoria electronica = new Categoria("C1", "Electrónica", "Productos electrónicos");

        // ========== CREACIÓN DE PRODUCTOS ==========
        System.out.println("\n=== Creando productos ===");
        // Crea un producto Laptop y lo asocia a la categoría electrónica
        Producto laptop = new Producto("P1", "Laptop", 15000.0, 10, electronica);
        // Crea un producto Mouse y lo asocia a la categoría electrónica
        Producto mouse = new Producto("P2", "Mouse", 250.0, 50, electronica);

        // Agrega los productos a la categoría
        electronica.agregarProducto(laptop);
        electronica.agregarProducto(mouse);

        // ========== CREACIÓN DE CLIENTE ==========
        System.out.println("\n=== Creando cliente ===");
        // Crea un cliente con datos básicos
        Cliente cliente1 = new Cliente("C1", "Ana García", "ana@email.com", "555-1234");
        cliente1.registrarCliente();  // Registra al cliente en el sistema

        // ========== PROCESO DE VENTA ==========
        System.out.println("\n=== Procesando venta ===");
        // Crea una nueva venta asociada al cliente
        Venta venta1 = new Venta("V1", cliente1);

        // Agrega productos a la venta (1 laptop y 2 mouses)
        venta1.agregarProducto(laptop, 1);
        venta1.agregarProducto(mouse, 2);

        // Procesa la venta (la agrega al historial del cliente)
        venta1.procesarVenta();

        // Genera y muestra el ticket de la venta
        venta1.generarTicket();

        // ========== MOSTRAR HISTORIAL DEL CLIENTE ==========
        System.out.println("\n=== Historial de compras del cliente ===");
        // Muestra todas las ventas en el historial del cliente
        cliente1.mostrarHistorial();

        // ========== PRUEBA DE INVENTARIO ==========
        System.out.println("\n=== Probando sistema de inventario ===");
        Inventario inventario = new Inventario();
        inventario.agregarProducto(laptop);
        inventario.agregarProducto(mouse);

        // Verifica stock de un producto
        if (inventario.verificarStock(laptop, 5)) {
            System.out.println("Stock suficiente de Laptop");
        } else {
            System.out.println("Stock insuficiente de Laptop");
        }

        // Genera alertas de stock bajo
        inventario.alertaStockBajo(15);
    }
}