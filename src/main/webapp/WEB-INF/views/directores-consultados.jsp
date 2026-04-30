<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Directores Consultados</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Directores Consultados en esta Sesión</h1>
        
        <c:choose>
            <c:when test="${not empty historial}">
                <ul>
                    <c:forEach var="dir" items="${historial}">
                        <li>${dir}</li>
                    </c:forEach>
                </ul>
            </c:when>
            <c:otherwise>
                <p>No se ha consultado ningún director todavía.</p>
            </c:otherwise>
        </c:choose>

        <div style="margin-top: 30px; text-align: center; display: flex; justify-content: center; gap: 10px;">
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-primary">Nueva Consulta (Reiniciar Sesión)</a>
            <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-info">Inicio</a>
        </div>
    </div>
</body>
</html>
