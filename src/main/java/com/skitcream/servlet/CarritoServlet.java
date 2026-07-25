package com.skitcream.servlet;

import java.io.IOException;
import java.sql.SQLException;

import com.skitcream.dao.CarritoDAO;
import com.skitcream.modelo.CarritoItem;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;

// Servlet que atiende las peticiones del carrito de compras en la ruta /carrito
@WebServlet("/carrito")
public class CarritoServlet extends HttpServlet {

    private CarritoDAO carritoDAO = new CarritoDAO();

    // ================== MÉTODO GET: mostrar el carrito de la sesión actual ==================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            // Cada visitante tiene un id de sesión único, que usamos como identificador del carrito
            HttpSession session = request.getSession();
            String sesionId = session.getId();

            List<CarritoItem> items = carritoDAO.listarPorSesion(sesionId);
            request.setAttribute("items", items);

            request.getRequestDispatcher("carrito.jsp").forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Error al listar el carrito", e);
        }
    }

    // ================== MÉTODO POST: agregar, actualizar o eliminar un item del carrito ==================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();
            String sesionId = session.getId();
            String accion = request.getParameter("accion");

            // El parámetro "accion" decide cuál operación del DAO se ejecuta
            if ("agregar".equals(accion)) {
                int productoId = Integer.parseInt(request.getParameter("productoId"));
                int cantidad = Integer.parseInt(request.getParameter("cantidad"));
                carritoDAO.agregarItem(sesionId, productoId, cantidad);

            } else if ("actualizar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                int cantidad = Integer.parseInt(request.getParameter("cantidad"));
                carritoDAO.actualizarCantidad(id, cantidad);

            } else if ("eliminar".equals(accion)) {
                int id = Integer.parseInt(request.getParameter("id"));
                carritoDAO.eliminarItem(id);
            }

            // Redirige a /carrito (GET) para mostrar la lista actualizada y evitar reenvíos del formulario
            response.sendRedirect("carrito");
        } catch (SQLException e) {
            throw new ServletException("Error al modificar el carrito", e);
        }
    }
}