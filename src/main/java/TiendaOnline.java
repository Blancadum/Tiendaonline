import java.util.ArrayList;
import java.util.Scanner;

public class TiendaOnline {
    private ArrayList<Producto> catalogo;
    private ArrayList<Cliente> clientes;
    private ArrayList<Pedido> pedidos;
    private Cliente clienteActual;
    private Carrito carrito;
    private int contadorPedidos;

    public TiendaOnline() {
        this.catalogo = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.pedidos = new ArrayList<>();
        this.carrito = new Carrito();
        this.contadorPedidos = 1;
    }

    public static void main(String[] args) {
        new TiendaOnline().iniciar();
    }

    private void iniciar() {
        cargarCatalogo();
        cargarClientes();

        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            mostrarMenu();
            int opcion = leerInt(sc, "Elige: ");

            switch (opcion) {
                case 1:
                    mostrarCatalogo();
                    break;
                case 2:
                    seleccionarCliente(sc);
                    break;
                case 3:
                    agregarAlCarrito(sc);
                    break;
                case 4:
                    verCarrito();
                    break;
                case 5:
                    procesarCompra(sc);
                    break;
                case 6:
                    verPedidos();
                    break;
                case 0:
                    salir = true;
                    System.out.println("👋 ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("❌ Opción no válida");
            }
        }
        sc.close();
    }

    private void mostrarMenu() {
        System.out.println("\n=== TIENDA ONLINE ===");
        if (clienteActual != null) {
            System.out.println("👤 Cliente: " + clienteActual.getNombre());
        }
        System.out.println("1. Ver catálogo");
        System.out.println("2. Seleccionar cliente");
        System.out.println("3. Agregar al carrito");
        System.out.println("4. Ver carrito");
        System.out.println("5. Procesar compra");
        System.out.println("6. Ver pedidos");
        System.out.println("0. Salir");
    }

    private void cargarCatalogo() {
        catalogo.add(new Producto(1, "Laptop", 899.99, 10));
        catalogo.add(new Producto(2, "Mouse", 29.99, 50));
        catalogo.add(new Producto(3, "Teclado", 79.99, 30));
        catalogo.add(new Producto(4, "Monitor", 299.99, 15));
        catalogo.add(new Producto(5, "Auriculares", 149.99, 25));
    }

    private void cargarClientes() {
        clientes.add(new Cliente(1, "Juan García", "juan@email.com", "Calle A 123"));
        clientes.add(new Cliente(2, "María López", "maria@email.com", "Calle B 456"));
        clientes.add(new Cliente(3, "Pedro Martín", "pedro@email.com", "Calle C 789"));
    }

    private void mostrarCatalogo() {
        System.out.println("\n=== CATÁLOGO ===");
        for (Producto p : catalogo) {
            System.out.println("  " + p.getInfo());
        }
    }

    private void seleccionarCliente(Scanner sc) {
        System.out.println("\n=== CLIENTES ===");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.printf("%d. %s\n", i + 1, clientes.get(i).getNombre());
        }
        int indice = leerInt(sc, "Selecciona cliente (número): ") - 1;
        if (indice >= 0 && indice < clientes.size()) {
            clienteActual = clientes.get(indice);
            carrito = new Carrito();
            System.out.println("✅ Cliente seleccionado: " + clienteActual.getNombre());
        } else {
            System.out.println("❌ Cliente no encontrado");
        }
    }

    private void agregarAlCarrito(Scanner sc) {
        if (clienteActual == null) {
            System.out.println("❌ Debes seleccionar un cliente primero");
            return;
        }

        System.out.println("\n=== AGREGAR PRODUCTO ===");
        mostrarCatalogo();
        int idProducto = leerInt(sc, "ID del producto: ");
        int cantidad = leerInt(sc, "Cantidad: ");

        Producto producto = buscarProducto(idProducto);
        if (producto != null) {
            carrito.agregarProducto(producto, cantidad);
        } else {
            System.out.println("❌ Producto no encontrado");
        }
    }

    private void verCarrito() {
        if (clienteActual == null) {
            System.out.println("❌ Debes seleccionar un cliente primero");
            return;
        }
        carrito.verCarrito();
    }

    private void procesarCompra(Scanner sc) {
        if (clienteActual == null) {
            System.out.println("❌ Debes seleccionar un cliente primero");
            return;
        }
        if (carrito.estaVacio()) {
            System.out.println("❌ Carrito vacío");
            return;
        }

        double subtotal = carrito.calcularSubtotal();
        double impuesto = subtotal * 0.21;
        double total = subtotal + impuesto;

        System.out.println("\n=== RESUMEN DE COMPRA ===");
        System.out.printf("Subtotal: %.2f€\n", subtotal);
        System.out.printf("IVA (21%%): %.2f€\n", impuesto);
        System.out.printf("Total: %.2f€\n", total);

        String confirmar = leerString(sc, "\n¿Confirmar compra? (s/n): ").toLowerCase();
        if (confirmar.equals("s")) {
            if (clienteActual.descontarMonedero(total)) {
                // Restar stock
                for (int i = 0; i < carrito.getItems().size(); i++) {
                    carrito.getItems().get(i).restarStock(carrito.getCantidades().get(i));
                }

                // Crear pedido
                Pedido pedido = new Pedido(contadorPedidos++, clienteActual, total);
                pedidos.add(pedido);

                System.out.println("✅ Compra realizada");
                System.out.println(pedido.getInfo());
                carrito = new Carrito();
            } else {
                System.out.println("❌ Saldo insuficiente");
            }
        } else {
            System.out.println("❌ Compra cancelada");
        }
    }

    private void verPedidos() {
        if (clienteActual == null) {
            System.out.println("❌ Debes seleccionar un cliente primero");
            return;
        }

        System.out.println("\n=== MIS PEDIDOS ===");
        boolean encontrado = false;
        for (Pedido p : pedidos) {
            if (p.getCliente().getId() == clienteActual.getId()) {
                System.out.println("  " + p.getInfo());
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("📭 No tienes pedidos");
        }
    }

    private Producto buscarProducto(int id) {
        for (Producto p : catalogo) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private int leerInt(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Debes ingresar un número");
            }
        }
    }

    private String leerString(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
}
