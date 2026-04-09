package com.aulas.spring.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.aulas.spring.entities.Usuario;
import com.aulas.spring.services.UsuarioServices;

@RestController
@RequestMapping(value = "/usuario")
public class UsuarioController {
	
	@Autowired
	private UsuarioServices service;

	@GetMapping
	public List<Usuario> procurarTodos(){
		List<Usuario> listaUsuario = service.procurarTodos();
		return listaUsuario;
	}
	@GetMapping(value = "/{id}")
	public Usuario procurarPorId(@PathVariable Integer id){
		return service.procurarId(id);
	}
	@PostMapping
	public String adicionarUsuario(@RequestBody Usuario usuario) {
		String response = service.adicionarUsuario(usuario);
		return response;
	}
	@PutMapping (value = "/{id}")
	public String editarUsuario(@PathVariable Integer id, @RequestBody Usuario usuario) {
		String response = service.editarUsuario(id, usuario);
		return response;
	}
	@DeleteExchange(value = "/{id}")  
	public void excluirUsuario(@PathVariable Integer id) {
		service.excluirUsuario(id);
	}
}
