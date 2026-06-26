<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Libros y Autores</title>
<link rel="stylesheet" href="/css/styles.css">
</head>
<body>
	<h1>Lista de libros</h1>
	<ul>
		<c:forEach var="libro" items="${listaLibros}">
			<li>
				<a href="/libros/${libro}">${libro}</a>
			</li>
		</c:forEach>
	</ul>
	<a href="/libros/formulario">Agregar nuevo libro</a>
</body>
</html>
