package mx.com.ubam.isc.controler;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import mx.com.ubam.isc.service.*;
import mx.com.ubam.isc.usuarios.Usuario;
@Controller
public class controlador {
	@GetMapping("/registro")
	public String mostrarFormularioRegistro(Model model) {
	    model.addAttribute("usuario", new Usuario()); // Pasa un objeto Usuario vacío
	    return "registro"; // Devuelve el nombre de la plantilla HTML
	}
	@PostMapping("/registro")
	public String registrarUsuario(@ModelAttribute("usuario") Usuario usuario) {
	    Servicio servicio = new Servicio();
		servicio.guardar(usuario);
	    return "redirect:/usuarios"; // Redirige a la lista
	}
	@GetMapping("/usuarios")
	public String listarUsuarios(Model model) {
		Servicio servicio = new Servicio();
	    model.addAttribute("usuarios", servicio.listarTodos());
	    return "lista-usuarios";
	}
}
