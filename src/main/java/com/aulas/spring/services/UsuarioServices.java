package com.aulas.spring.services;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aulas.spring.entities.Usuario;
import com.aulas.spring.repositories.UsuarioRepository;

@Service
public class UsuarioServices {

	@Autowired
	private UsuarioRepository repository;
	
	
	public List <Usuario> procurarTodos(){
		return repository.findAll();
	}
	
	public Usuario procurarId(Integer id) {
		return repository.findById(id).get();
	}
	
	public String adicionarUsuario(Usuario usuario) {
		repository.save(usuario);
		return "Usuario adcionado com sucesso!";
	}
	
	public String editarUsuario(Integer id, Usuario usuario) {
		Usuario response = repository.findById(id).get();
		response.setNome(usuario.getNome());
		response.setEmail(usuario.getEmail());
		response.setSenha(usuario.getSenha());
		repository.save(response);
		return "Usuário editado com sucesso";
	}
	
	public void excluirUsuario(Integer id) {
		Usuario excluir = repository.findById(id).get();
		repository.delete(excluir);
	}
}
