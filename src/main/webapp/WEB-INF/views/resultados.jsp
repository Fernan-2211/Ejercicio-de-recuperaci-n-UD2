<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Resultados de la Búsqueda</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Películas de ${director}</h1>
        
        <table>
            <thead>
                <tr>
                    <th>Título</th>
                    <th>Fecha de Estreno</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="p" items="${peliculas}">
                    <tr>
                        <td>${p.titulo}</td>
                        <td>
                            <!-- Usamos fmt para formatear la fecha -->
                            ${p.fecha.toLocalDate()}
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>

        <div style="margin-top: 30px; text-align: center;">
            <p>¿Desea realizar otra consulta?</p>
            <a href="${pageContext.request.contextPath}/consultar" class="btn btn-primary">Sí (Volver)</a>
            <a href="${pageContext.request.contextPath}/finalizar" class="btn btn-danger">No (Finalizar)</a>
        </div>
    </div>
</body>
</html>
