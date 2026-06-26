<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle de Libro</title>
<link rel="stylesheet" href="/css/styles.css">
</head>
<body>
	<h1>Detalle de libro</h1>

	<c:if test="${not empty mensajeError}">
		<p class="mensaje-error">${mensajeError}</p>
	</c:if>

	<c:if test="${empty mensajeError}">
		<p>${nombreLibro}</p>
		<p>Autor: ${nombreAutor}</p>
	</c:if>

	<a href="/libros"><button>Volver a la lista de libros</button></a>
</body>
</html>
