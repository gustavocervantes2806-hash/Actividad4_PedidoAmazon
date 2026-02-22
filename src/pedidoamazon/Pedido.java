/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pedidoamazon;

import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private Long pedidoId;
    private Double total;
    private String fecha;

    private Cliente cliente;

    private List<LineaDeDetalle> lineas;

    public Pedido(Long pedidoId, Double total, String fecha, Cliente cliente) {
        this.pedidoId = pedidoId;
        this.total = total;
        this.fecha = fecha;
        this.cliente = cliente;
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(LineaDeDetalle linea) {
        this.lineas.add(linea);
    }

    public Long getPedidoId() { return pedidoId; }
    public void setPedidoId(Long pedidoId) { this.pedidoId = pedidoId; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public List<LineaDeDetalle> getLineas() { return lineas; }
}