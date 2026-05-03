import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Pedido {
    private int id;
    private Cliente cliente;
    private double total;
    private LocalDateTime fecha;
    private String estado; // "pendiente", "enviado", "entregado"

    public Pedido(int id, Cliente cliente, double total) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        this.fecha = LocalDateTime.now();
        this.estado = "pendiente";
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public double getTotal() { return total; }
    public LocalDateTime getFecha() { return fecha; }
    public String getEstado() { return estado; }

    public void cambiarEstado(String nuevoEstado) {
        if (nuevoEstado.equals("pendiente") || nuevoEstado.equals("enviado") || nuevoEstado.equals("entregado")) {
            estado = nuevoEstado;
        }
    }

    public String getInfo() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        return String.format("Pedido #%d | Cliente: %s | Total: %.2f€ | Estado: %s | Fecha: %s",
                id, cliente.getNombre(), total, estado, fecha.format(formato));
    }

    @Override
    public String toString() {
        return getInfo();
    }
}
