import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Pruebas de Producto - Tienda Online Blanca")
public class ProductoTest {

    private Producto producto;

    @BeforeEach
    void setUp() {
        producto = new Producto(1, "Laptop", 899.99, 10);
    }

    @Test
    @DisplayName("Constructor inicializa correctamente")
    void testConstructor() {
        assertEquals(1, producto.getId());
        assertEquals("Laptop", producto.getNombre());
        assertEquals(899.99, producto.getPrecio());
        assertEquals(10, producto.getStock());
    }

    @Test
    @DisplayName("Verifica stock disponible")
    void testTieneStock() {
        assertTrue(producto.tieneStock(5));
        assertTrue(producto.tieneStock(10));
        assertFalse(producto.tieneStock(11));
    }

    @Test
    @DisplayName("Resta stock correctamente")
    void testRestarStock() {
        producto.restarStock(3);
        assertEquals(7, producto.getStock());
    }

    @Test
    @DisplayName("Agrega stock correctamente")
    void testAgregarStock() {
        producto.agregarStock(5);
        assertEquals(15, producto.getStock());
    }

    @Test
    @DisplayName("Getters retornan valores correctos")
    void testGetters() {
        assertEquals(1, producto.getId());
        assertEquals("Laptop", producto.getNombre());
        assertEquals(899.99, producto.getPrecio());
    }

    @Test
    @DisplayName("getInfo retorna formato correcto")
    void testGetInfo() {
        String info = producto.getInfo();
        assertNotNull(info);
        assertTrue(info.contains("1"));
        assertTrue(info.contains("Laptop"));
        assertTrue(info.contains("899.99"));
    }

    @Test
    @DisplayName("No resta stock si no hay cantidad")
    void testRestarStockInsuficiente() {
        producto.restarStock(20);
        assertEquals(10, producto.getStock());
    }

    @Test
    @DisplayName("Múltiples productos con diferentes precios")
    void testMultiplesProductos() {
        Producto p1 = new Producto(1, "Laptop", 899.99, 5);
        Producto p2 = new Producto(2, "Mouse", 29.99, 50);
        Producto p3 = new Producto(3, "Teclado", 79.99, 30);

        assertEquals(899.99, p1.getPrecio());
        assertEquals(29.99, p2.getPrecio());
        assertEquals(79.99, p3.getPrecio());
    }

    @Test
    @DisplayName("toString retorna mismo resultado que getInfo")
    void testToString() {
        assertEquals(producto.getInfo(), producto.toString());
    }
}
