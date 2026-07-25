package com.skitcream.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.skitcream.conexion.ConexionBD;
import com.skitcream.modelo.CarritoItem;

// Clase encargada de toda la comunicación con la tabla carrito_item en la base de datos
public class CarritoDAO {

    // ================== MÉTODO: agregar un producto al carrito ==================
    public void agregarItem(String sesionId, int productoId, int cantidad) throws SQLException {
        String sql = "INSERT INTO carrito_item (sesion_id, producto_id, cantidad) VALUES (?, ?, ?)";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sesionId);
            ps.setInt(2, productoId);
            ps.setInt(3, cantidad);
            ps.executeUpdate();
        }
    }

    // ================== MÉTODO: listar los productos del carrito de una sesión ==================
    // Hace un JOIN con la tabla productos para traer nombre y precio junto con la cantidad
    public List<CarritoItem> listarPorSesion(String sesionId) throws SQLException {
        List<CarritoItem> items = new ArrayList<>();
        String sql = "SELECT ci.id, ci.sesion_id, ci.producto_id, ci.cantidad, "
                   + "p.nombre, p.precio "
                   + "FROM carrito_item ci "
                   + "JOIN productos p ON ci.producto_id = p.id "
                   + "WHERE ci.sesion_id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, sesionId);
            try (ResultSet rs = ps.executeQuery()) {
                // Recorre cada fila del resultado y arma un objeto CarritoItem por fila
                while (rs.next()) {
                    CarritoItem item = new CarritoItem();
                    item.setId(rs.getInt("id"));
                    item.setSesionId(rs.getString("sesion_id"));
                    item.setProductoId(rs.getInt("producto_id"));
                    item.setCantidad(rs.getInt("cantidad"));
                    item.setNombreProducto(rs.getString("nombre"));
                    item.setPrecio(rs.getDouble("precio"));
                    items.add(item);
                }
            }
        }
        return items;
    }

    // ================== MÉTODO: actualizar la cantidad de un producto en el carrito ==================
    public void actualizarCantidad(int id, int nuevaCantidad) throws SQLException {
        String sql = "UPDATE carrito_item SET cantidad = ? WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, nuevaCantidad);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    // ================== MÉTODO: eliminar un producto del carrito ==================
    public void eliminarItem(int id) throws SQLException {
        String sql = "DELETE FROM carrito_item WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}