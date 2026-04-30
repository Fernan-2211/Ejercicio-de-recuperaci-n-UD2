<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Registro Administrador</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container" style="max-width: 400px;">
        <h1>Nuevo Administrador</h1>
        
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>

        <form action="${pageContext.request.contextPath}/registro" method="post">
            <div class="form-group">
                <label for="login">Usuario:</label>
                <input type="text" id="login" name="login" required>
            </div>
            <div class="form-group">
                <label for="clave">Clave:</label>
                <input type="password" id="clave" name="clave" required>
            </div>
            <div style="text-align: center;">
                <button type="submit" class="btn btn-success">Registrar</button>
                <a href="${pageContext.request.contextPath}/login" class="btn btn-info">Volver</a>
            </div>
        </form>
    </div>
</body>
</html>
