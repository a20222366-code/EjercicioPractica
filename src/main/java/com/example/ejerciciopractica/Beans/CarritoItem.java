package com.example.ejerciciopractica.Beans;

import java.sql.Timestamp;

public class CarritoItem {
    private int idItem;
    private int idUsuario;
    private int idProducto;
    private int cantidad;
    private Timestamp agregadoEn; //no es necesario

    public int getIdItem() {
        return idItem;
    }

    public void setIdItem(int idItem) {
        this.idItem = idItem;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Timestamp getAgregadoEn() {
        return agregadoEn;
    }

    public void setAgregadoEn(Timestamp agregadoEn) {
        this.agregadoEn = agregadoEn;
    }
}
