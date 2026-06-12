
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Nuevo Producto</title>
</head>
<body>

<jsp:include page="navbar.jsp"/>

<h1>Nuevo Producto</h1>

<form action="ProductoServlet" method="post">

  <%--Ingresamos valores del producto nuevo--%>
  <label>Categoría:</label>
  <select name="idCategoria" required>
    <option value="1">Tecnología</option>
    <option value="2">Hogar</option>
    <option value="3">Ropa</option>
  </select>
  <br><br>



  <label>Nombre:</label>
  <input type="text" name="nombre" required>
  <br><br>

  <label>Descripción:</label>
  <input type="text" name="descripcion" required>
  <br><br>

  <label>Precio:</label>
  <input type="number" step="0.01" name="precio" required>
  <br><br>

  <label>Stock:</label>
  <input type="number" name="stock" required>
  <br><br>

  <button type="submit">Guardar</button>


</form>

</body>
</html>





