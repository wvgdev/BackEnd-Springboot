package com.projetoCRUD.projeto_crud.entities;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="personagem_id")
    private Long id;

    @Column(nullable=false)
    private String nome;

    @OneToMany(mappedBy = "personagem")
    @Column(nullable=false)
    @JsonBackReference
    private List<Jogador> jogadores;
    
    public Personagem() {
    	
    }
    
    public Personagem(Long id, String nome, List<Jogador> jogadores) {
    	this.id=id;
    	this.nome = nome;
    	this.jogadores = jogadores;
    }
	
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public List<Jogador> getJogadores() {
		return jogadores;
	}
	public void setJogadores(List<Jogador> jogadores) {
		this.jogadores = jogadores;
	}
	
	
	
	
}
