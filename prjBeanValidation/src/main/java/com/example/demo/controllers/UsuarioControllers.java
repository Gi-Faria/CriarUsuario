package com.example.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Usuario;
import com.example.demo.services.UsuarioService;

@RestController
@RequestMapping("/usuario")
public class UsuarioControllers {
	
	private final UsuarioService usuarioService;
	
	public UsuarioControllers(UsuarioService usuarioService) {
		this.usuarioService = usuarioService;
	}
	
	public Usuario criarUsuario(@RequestBody Usuario usuario) {
		return usuarioService.saveUsuario(usuario);
	}
	
	@GetMapping("/{id}")
	public Usuario getUsuario(@PathVariable Long id) {
		return usuarioService.getUsuarioById(id);
	}
	
	@GetMapping
	public List<Usuario> getAllUsuario() {
		return usuarioService.getAllUsuarios();
		
	}

}
