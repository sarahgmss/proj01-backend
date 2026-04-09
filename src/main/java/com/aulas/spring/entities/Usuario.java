package com.aulas.spring.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

   
/*para mapear a classe, atributos e mét para que o String Data JPA 
 * consiga ler, usaremos as annotações (@entity)*/

@Entity 
public class Usuario { 

	@Id  //é a chave primaria, e ainda tem autoincrement
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String nome;
	private String senha;
	private String email;
	
	public Usuario() {}
	
	public Usuario(Integer id, String nome, String senha, String email) {
		super();
		this.id = id;
		this.nome = nome;
		this.senha = senha;
		this.email = email;
	
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}
	
	
