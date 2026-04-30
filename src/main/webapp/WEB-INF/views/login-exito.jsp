<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Panel de Administración</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Bienvenido, ${usuarioLogado.login}</h1>
        <p>Has iniciado sesión correctamente como administrador.</p>
        <p><strong>Tus datos:</strong></p>
        <ul>
            <li>Login: ${usuarioLogado.login}</li>
            <li>ID de Usuario: ${usuarioLogado.id}</li>
        </ul>
        
        <div style="margin-top: 30px; text-align: center; display: flex; flex-wrap: wrap; justify-content: center; gap: 10px;">
            <a href="${pageContext.request.contextPath}/mantenimiento" class="btn btn-primary">Mantenimiento de Películas</a>
            <a href="${pageContext.request.contextPath}/registro" class="btn btn-success">Registrar Nuevo Administrador</a>
            <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-info">Volver al Inicio</a>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger">Cerrar Sesión</a>
        </div>
    </div>
</body>
</html>
