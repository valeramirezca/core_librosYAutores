<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Agregar Libro</title>
<link rel="stylesheet" href="/css/styles.css">
</head>
<body>
	<h1>Agregar nuevo libro</h1>

	<form action="/procesa/libro" method="post">

		<label for="nombreLibro">Nombre del libro:</label>
		<input type="text" id="nombreLibro" name="nombreLibro" required>

		<label for="nombreAutor">Nombre del autor:</label>
		<input type="text" id="nombreAutor" name="nombreAutor" required>

		<button type="submit">Agregar Libro</button>

	</form>

	<a href="/libros"><button>Volver a la lista de libros</button></a>
</body>
</html>
