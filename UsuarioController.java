package example.pagina.login.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import example.pagina.dto.UsuarioDto;
import example.pagina.login.entity.Usuario;
import example.pagina.login.repositories.UsuarioRepositories;
import jakarta.validation.Valid;

@RestController
public class UsuarioController {

	@Autowired
	UsuarioRepositories usuarioRepository;

	@PostMapping(value = "cadastro")
	public ResponseEntity<?> saveUser(@Valid @RequestBody UsuarioDto user) {
		Usuario usuario = new Usuario(user.getNome(), user.getEmail(), user.getPassword());
		usuarioRepository.save(usuario);
		return ResponseEntity.ok("usuario salvo com sucesso");
	}

	@GetMapping(value = "Fiama")
	public List<Usuario> listarUsuarios1() {
		List<Usuario> listaDeUsuarios = usuarioRepository.findAll();
		return listaDeUsuarios;
	}

	@GetMapping(value = "Vitinho")
	public List<Usuario> listarUsuarios() {
		return usuarioRepository.findAll();
	}

}
