package com.valentina.controladores;

import java.util.HashMap;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ControladorLibros {

	private static HashMap<String, String> listaLibros = new HashMap<String, String>();

	public ControladorLibros() {
		listaLibros.put("Odisea", "Homero");
		listaLibros.put("Don Quijote de la Mancha", "Miguel de Cervantes");
		listaLibros.put("El Código Da Vinci", "Dan Brown");
		listaLibros.put("Alicia en el país de las maravillas", "Lewis Carroll");
		listaLibros.put("El Hobbit", "J.R.R. Tolkien");
		listaLibros.put("El alquimista", "Paulo Coelho");
	}

//mostrar la lista de libros
	@GetMapping("/libros")
	public String desplegarLibros(Model model) {
		model.addAttribute("listaLibros", listaLibros.keySet());
		return "libros.jsp";
	}
//mostrar el detalle de un libro
	@GetMapping("/libros/{nombre}")
	public String desplegarDetalleLibro(@PathVariable("nombre") String nombre, Model model) {
//		Se obtiene el autor del libro a partir del nombre del libro
		String autor = listaLibros.get(nombre);
//		Se agrega el nombre del libro y el autor al modelo para mostrarlos en la vista
		if (autor != null) {
			model.addAttribute("nombreLibro", nombre);
			model.addAttribute("nombreAutor", autor);
		} else {
			model.addAttribute("mensajeError", "El libro no se encuentra en nuestra lista.");
		}

		return "detalleLibro.jsp";
	}

//para mostrar el formulario de agregar un libro 
	@GetMapping("/libros/formulario")
	public String formularioAgregarLibro() {
		return "formularioLibros.jsp";
	}
//para procesar el formulario de agregar un libro
	@PostMapping("/procesa/libro")
	public String procesarAgregarLibro(@RequestParam("nombreLibro") String nombreLibro,
			@RequestParam("nombreAutor") String nombreAutor) {

//		Se agrega el libro a la lista de libros con su autor correspondiente
		listaLibros.put(nombreLibro, nombreAutor);
		return "redirect:/libros";
	}
}
