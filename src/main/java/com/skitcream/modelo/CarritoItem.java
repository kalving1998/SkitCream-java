package com.skitcream.modelo;

public class CarritoItem {
    private int id;
    private String sesionId;
    private int productoId;
    private int cantidad;

    // Campos extra, no están en la tabla, los llenamos al consultar
    private String nombreProducto;
    private double precio;

    public CarritoItem() {
    }

    public CarritoItem(int id, String sesionId, int productoId, int cantidad) {
        this.id = id;
        this.sesionId = sesionId;
        this.productoId = productoId;
        this.cantidad = cantidad;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getSesionId() { return sesionId; }
    public void setSesionId(String sesionId) { this.sesionId = sesionId; }

    public int getProductoId() { return productoId; }
    public void setProductoId(int productoId) { this.productoId = productoId; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public double getSubtotal() {
        return precio * cantidad;
    }
}