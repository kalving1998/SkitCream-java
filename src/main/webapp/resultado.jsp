<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.skitcream.modelo.Producto" %>

<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Lista de Productos - SkitCream</title>
</head>
<body>
    <h1>Productos guardados</h1>

    <table border="1" cellpadding="8">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Categoría</th>
        <th>Precio</th>
        <th>Descripción</th>
        <th>Acción</th>
    </tr>

    <%
        List<Producto> productos = (List<Producto>) request.getAttribute("productos");
        if (productos != null) {
            for (Producto p : productos) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getNombre() %></td>
        <td><%= p.getCategoria() %></td>
        <td>$<%= p.getPrecio() %></td>
        <td><%= p.getDescripcion() %></td>
        <td>
            <form action="carrito" method="post" style="display:inline">
                <input type="hidden" name="accion" value="agregar">
                <input type="hidden" name="productoId" value="<%= p.getId() %>">
                <input type="number" name="cantidad" value="1" min="1" style="width:50px">
                <button type="submit">Agregar al carrito</button>
            </form>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>

<br>
<a href="carrito">Ver mi carrito</a>
<br>
<a href="formulario.html">Volver al formulario</a>
</body>
</html>