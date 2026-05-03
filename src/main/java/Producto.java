public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }

    public boolean tieneStock(int cantidad) {
        return stock >= cantidad;
    }

    public void restarStock(int cantidad) {
        if (tieneStock(cantidad)) {
            stock -= cantidad;
        }
    }

    public void agregarStock(int cantidad) {
        stock += cantidad;
    }

    public String getInfo() {
        return String.format("%d | %s | %.2f€ | Stock: %d", id, nombre, precio, stock);
    }

    @Override
    public String toString() {
        return getInfo();
    }
}
