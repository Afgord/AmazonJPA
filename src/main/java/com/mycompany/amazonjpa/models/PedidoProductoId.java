/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.amazonjpa.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

/**
 *
 * @author cmartinez
 */
@Embeddable
public class PedidoProductoId implements Serializable {

    @Column(name = "id_pedido")
    private Long idPedido;
    @Column(name = "id_producto")
    private Long idProducto;

    public PedidoProductoId() {
    }

    public PedidoProductoId(Long idPedido, Long idProducto) {
        this.idPedido = idPedido;
        this.idProducto = idProducto;
    }

    public Long getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Long idPedido) {
        this.idPedido = idPedido;
    }

    public Long getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Long idProducto) {
        this.idProducto = idProducto;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        hash = 67 * hash + Objects.hashCode(this.idPedido);
        hash = 67 * hash + Objects.hashCode(this.idProducto);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final PedidoProductoId other = (PedidoProductoId) obj;
        if (!Objects.equals(this.idPedido, other.idPedido)) {
            return false;
        }
        return Objects.equals(this.idProducto, other.idProducto);
    }

    @Override
    public String toString() {
        return "PedidoProductoId{" + "idPedido=" + idPedido + ", idProducto=" + idProducto + '}';
    }
}
