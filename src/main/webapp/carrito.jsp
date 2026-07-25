<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.skitcream.modelo.CarritoItem"%>
<!DOCTYPE html>
<html>
<head>
    <title>Mi Carrito - SkitCream</title>
</head>
<body>
    <h1>Mi carrito de compras</h1>

    <%
        List<CarritoItem> items = (List<CarritoItem>) request.getAttribute("items");
        double total = 0;
    %>

    <table border="1" cellpadding="8">
        <tr>
            <th>Producto</th>
            <th>Cantidad</th>
            <th>Precio</th>
            <th>Subtotal</th>
            <th>Acciones</th>
        </tr>
        <% for (CarritoItem item : items) { 
               total += item.getSubtotal();
        %>
        <tr>
            <td><%= item.getNombreProducto() %></td>
            <td>
                <form action="carrito" method="post" style="display:inline">
                    <input type="hidden" name="accion" value="actualizar">
                    <input type="hidden" name="id" value="<%= item.getId() %>">
                    <input type="number" name="cantidad" value="<%= item.getCantidad() %>" min="1" style="width:50px">
                    <button type="submit">Actualizar</button>
                </form>
            </td>
            <td>$<%= item.getPrecio() %></td>
            <td>$<%= item.getSubtotal() %></td>
            <td>
                <form action="carrito" method="post" style="display:inline">
                    <input type="hidden" name="accion" value="eliminar">
                    <input type="hidden" name="id" value="<%= item.getId() %>">
                    <button type="submit">Eliminar</button>
                </form>
            </td>
        </tr>
        <% } %>
    </table>

    <h2>Total: $<%= total %></h2>

</body>
</html>