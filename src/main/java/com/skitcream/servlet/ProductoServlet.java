package com.skitcream.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.skitcream.dao.ProductoDAO;
import com.skitcream.modelo.Producto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ProductoServlet")
public class ProductoServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ProductoDAO productoDAO = new ProductoDAO();

    // ================= MÉTODO GET: buscar producto por nombre =================
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombreBuscado = request.getParameter("nombre");
        List<Producto> productos;

        if (nombreBuscado != null && !nombreBuscado.isEmpty()) {
            productos = productoDAO.buscarPorNombre(nombreBuscado);
        } else {
            productos = productoDAO.consultarProductos();
        }

        request.setAttribute("productos", productos);
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }

    // ================= MÉTODO POST: guardar un producto nuevo =================
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nombre = request.getParameter("nombre");
        String categoria = request.getParameter("categoria");
        String precioTexto = request.getParameter("precio");
        String descripcion = request.getParameter("descripcion");

        double precio = Double.parseDouble(precioTexto);

        Producto nuevoProducto = new Producto(0, nombre, categoria, precio, descripcion);
        productoDAO.insertarProducto(nuevoProducto);

        List<Producto> productos = productoDAO.consultarProductos();
        request.setAttribute("productos", productos);
        request.getRequestDispatcher("resultado.jsp").forward(request, response);
    }
}