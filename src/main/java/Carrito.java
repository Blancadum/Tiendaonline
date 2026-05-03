import java.util.ArrayList;

public class Carrito {
    private ArrayList<Producto> items;
    private ArrayList<Integer> cantidades;

    public Carrito() {
        this.items = new ArrayList<>();
        this.cantidades = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            System.out.println("❌ Cantidad debe ser mayor a 0");
            return;
        }
        if (!producto.tieneStock(cantidad)) {
            System.out.println("❌ Stock insuficiente");
            return;
        }

        // Buscar si ya está en el carrito
        int indice = items.indexOf(producto);
        if (indice != -1) {
            cantidades.set(indice, cantidades.get(indice) + cantidad);
        } else {
            items.add(producto);
            cantidades.add(cantidad);
        }
        System.out.println("✅ Producto agregado");
    }

    public void eliminarProducto(int indice) {
        if (indice >= 0 && indice < items.size()) {
            items.remove(indice);
            cantidades.remove(indice);
            System.out.println("✅ Producto eliminado");
        }
    }

    public double calcularSubtotal() {
        double subtotal = 0.0;
        for (int i = 0; i < items.size(); i++) {
            subtotal += items.get(i).getPrecio() * cantidades.get(i);
        }
        return subtotal;
    }

    public boolean estaVacio() {
        return items.isEmpty();
    }

    public void verCarrito() {
        if (estaVacio()) {
            System.out.println("📭 Carrito vacío");
            return;
        }
        System.out.println("\n=== CARRITO ===");
        for (int i = 0; i < items.size(); i++) {
            Producto p = items.get(i);
            int cant = cantidades.get(i);
            System.out.printf("%d. %s x%d = %.2f€\n", i + 1, p.getNombre(), cant, p.getPrecio() * cant);
        }
        System.out.printf("Subtotal: %.2f€\n", calcularSubtotal());
    }

    public ArrayList<Producto> getItems() { return items; }
    public ArrayList<Integer> getCantidades() { return cantidades; }
}
