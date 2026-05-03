# 🛍️ TiendaOnline Base - Sistema de E-Commerce

![Tienda Online](tiendaonline.webp)

Un sistema **completo de tienda en línea** donde los clientes pueden comprar productos, gestionar carritos y ver pedidos. Versión **Base** para resolver paso a paso.

---

## 🎯 Características

✅ **Gestionar catálogo** - Productos con precio y stock
✅ **Múltiples clientes** - Sistema de monedero digital
✅ **Carrito de compras** - Agregar, quitar, ver contenido
✅ **Procesar compras** - Cálculo de IVA y descuento de saldo
✅ **Historial de pedidos** - Ver compras realizadas
✅ **Control de stock** - Verificar disponibilidad

---

## 🏗️ Estructura de Clases

```
Producto (nombre, precio, stock)
├─ métodos: tieneStock(), restarStock(), agregarStock()

Cliente (nombre, email, monedero)
├─ métodos: cargarMonedero(), descontarMonedero()

Carrito (items, cantidades)
├─ métodos: agregarProducto(), calcularSubtotal(), verCarrito()

Pedido (cliente, total, fecha, estado)
├─ métodos: cambiarEstado()

TiendaOnline (Main con menú)
└─ catálogo, clientes, carrito, pedidos
```

---

## 🔄 Pasos para Resolver

### **Paso 1: Clase Producto**
- Atributos: id, nombre, precio, stock
- Constructor que reciba los 4 parámetros
- Getters: getId(), getNombre(), getPrecio(), getStock()
- Métodos: tieneStock(), restarStock(), agregarStock()
- Método getInfo() con formato "id | nombre | precio€ | Stock: cantidad"

### **Paso 2: Clase Cliente**
- Atributos: id, nombre, email, direccion, saldoMonedero
- Constructor que reciba id, nombre, email, direccion
- Getters para todos los atributos
- Método cargarMonedero(cantidad) - suma si cantidad > 0
- Método descontarMonedero(cantidad) - retorna true si hay saldo

### **Paso 3: Clase Carrito**
- Atributos: items (ArrayList<Producto>), cantidades (ArrayList<Integer>)
- Método agregarProducto() - valida cantidad y stock
- Método eliminarProducto(indice)
- Método calcularSubtotal() - suma (precio × cantidad)
- Método verCarrito() - imprime con detalles
- Método estaVacio()

### **Paso 4: Clase Pedido**
- Atributos: id, cliente, total, fecha (LocalDateTime), estado
- Constructor que reciba id, cliente, total
- Getters para todos
- Método cambiarEstado(nuevoEstado) - valida valores

### **Paso 5: Clase Main (TiendaOnline)**
- Cargar catálogo con 5 productos
- Cargar 3 clientes
- Menú con 6 opciones (ver catálogo, seleccionar cliente, agregar carrito, ver carrito, comprar, ver pedidos)
- Procesar compra: validar saldo, calcular IVA (21%), crear pedido

---

## 💡 Conceptos Clave

| Concepto | Dónde | Por qué |
|----------|-------|--------|
| **ArrayList** | Catálogo, clientes, pedidos | Gestión dinámica de datos |
| **LocalDateTime** | Pedido | Registro de fecha/hora |
| **Validación** | Carrito, compra | Integridad de datos |
| **Scanner** | Menú interactivo | Entrada del usuario |
| **Cálculos** | IVA, subtotal | Operaciones matemáticas |

---

## 🧪 Pruebas Unitarias (JUnit + JaCoCo)

```bash
# Ejecutar todas las pruebas
mvn clean test

# Ver reporte de cobertura
# Se genera en: target/site/jacoco/index.html
```

**Tests incluidos:**
- ✅ ProductoTest → ~10 tests

**Cobertura esperada:** 80%+

---

## ✅ Checklist Final

- [ ] Producto creada con stock
- [ ] Cliente con monedero
- [ ] Carrito con ArrayList
- [ ] Pedido con fecha y estado
- [ ] TiendaOnline con menú
- [ ] Cargar catálogo de 5 productos
- [ ] Cargar 3 clientes
- [ ] Agregar al carrito
- [ ] Ver carrito con detalles
- [ ] Procesar compra con IVA
- [ ] Historial de pedidos
- [ ] Validación de saldo
- [ ] Control de stock
- [ ] Todas las pruebas pasan

---

**Abre los archivos en `PLANTILLAS/` y comienza a resolver!** 💻
