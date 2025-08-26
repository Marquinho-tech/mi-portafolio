<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Mis Proyectos</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
<%@ include file="includes/navbar.jspf" %>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<div class="container mt-5">
  <h2>Proyectos</h2>
  <div class="row">
    <c:forEach var="proyecto" items="${listaProyectos}">
      <div class="col-md-4">
        <div class="card mb-4 shadow-sm">
          <img src="${proyecto.imagen}" class="card-img-top" alt="Proyecto">
          <div class="card-body">
            <h5 class="card-title">${proyecto.nombre}</h5>
            <p class="card-text">${proyecto.descripcion}</p>
            <a href="${proyecto.link}" class="btn btn-primary" target="_blank" rel="noopener">Ver Proyecto</a>
          </div>
        </div>
      </div>
    </c:forEach>
  </div>
  <c:if test="${empty listaProyectos}">
    <div class="alert alert-info">No hay proyectos cargados. Ingresa a <b>/proyectos</b> (no <b>proyectos.jsp</b>) para que el servlet genere la lista.</div>
  </c:if>
</div>

<%@ include file="includes/footer.jspf" %>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
