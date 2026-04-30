<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Mantenimiento de Películas</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Mantenimiento de Películas</h1>
        
        <div style="margin-bottom: 20px;">
            <a href="${pageContext.request.contextPath}/mantenimiento?accion=nueva" class="btn btn-success">Alta Nueva Película</a>
            <a href="${pageContext.request.contextPath}/login" class="btn btn-info">Volver al Panel</a>
        </div>

        <table>
            <thead>
                <tr>
                    <th>Director</th>
                    <th>Título</th>
                    <th>Fecha</th>
                    <th>Acciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${peliculas}">
                    <tr>
                        <td>${p.director}</td>
                        <td>${p.titulo}</td>
                        <td>${p.fecha.toLocalDate()}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/mantenimiento?accion=eliminar&id=${p.id}" 
                               class="btn btn-danger" style="padding: 5px 10px;"
                               onclick="return confirm('¿Seguro que desea eliminar esta película?')">Eliminar</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>
