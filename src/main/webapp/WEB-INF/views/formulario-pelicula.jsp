<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>${titulo}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container" style="max-width: 500px;">
        <h1>${titulo}</h1>
        
        <form action="${pageContext.request.contextPath}/mantenimiento" method="post">
            <div class="form-group">
                <label for="director">Director:</label>
                <input type="text" id="director" name="director" required>
            </div>
            <div class="form-group">
                <label for="titulo">Título:</label>
                <input type="text" id="titulo" name="titulo" required>
            </div>
            <div class="form-group">
                <label for="fecha">Fecha de Estreno:</label>
                <input type="datetime-local" id="fecha" name="fecha" required>
            </div>
            <div style="text-align: center;">
                <button type="submit" class="btn btn-success">Guardar</button>
                <a href="${pageContext.request.contextPath}/mantenimiento" class="btn btn-info">Cancelar</a>
            </div>
        </form>
    </div>
</body>
</html>
