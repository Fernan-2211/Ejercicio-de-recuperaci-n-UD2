<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Consultar Directores</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Consulta de Películas</h1>
        
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/consultar" method="post">
            <div class="form-group">
                <label for="director">Nombre del Director:</label>
                <input type="text" id="director" name="director" required placeholder="Ej: Steven Spielberg">
            </div>
            <div style="text-align: center;">
                <button type="submit" class="btn btn-primary">Consultar</button>
                <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-info">Inicio</a>
            </div>
        </form>
    </div>
</body>
</html>
