public class Cliente {
    private int id;
    private String nombre;
    private String email;
    private String direccion;
    private double saldoMonedero;

    public Cliente(int id, String nombre, String email, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
        this.saldoMonedero = 0.0;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
    public String getDireccion() { return direccion; }
    public double getSaldoMonedero() { return saldoMonedero; }

    public void cargarMonedero(double cantidad) {
        if (cantidad > 0) {
            saldoMonedero += cantidad;
        }
    }

    public boolean descontarMonedero(double cantidad) {
        if (saldoMonedero >= cantidad) {
            saldoMonedero -= cantidad;
            return true;
        }
        return false;
    }

    public String getInfo() {
        return String.format("Cliente #%d | %s | %s | Monedero: %.2f€", id, nombre, email, saldoMonedero);
    }
}
