/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidoamazon;

public class Main {
    public static void main(String[] args) {
        
        // Agregación: Cliente existe independientemente
        Cliente cliente = new Cliente(1L, "Juan Perez", "juan@email.com");
        
        // Composición: LineaDeDetalle no existe sin Pedido
        LineaDeDetalle linea1 = new LineaDeDetalle("Zapatos", 2, 59.99);
        LineaDeDetalle linea2 = new LineaDeDetalle("Camisa", 1, 29.99);
        
        // Wrappers: pedidoId es Long y total es Double
        Pedido pedido = new Pedido(1001L, 149.97, "2026-02-22", cliente);
        pedido.agregarLinea(linea1);
        pedido.agregarLinea(linea2);
        
        // Mostrar resultados
        System.out.println("=== PEDIDO AMAZON ===");
        System.out.println("Pedido ID: " + pedido.getPedidoId());
        System.out.println("Cliente: " + pedido.getCliente().getNombre());
        System.out.println("Fecha: " + pedido.getFecha());
        System.out.println("Total: $" + pedido.getTotal());
        System.out.println("--- Detalle ---");
        for (LineaDeDetalle l : pedido.getLineas()) {
            System.out.println(l.getCantidad() + "x " + l.getProducto() + 
                             " - $" + l.getPrecioUnitario());
        }
    }
}
