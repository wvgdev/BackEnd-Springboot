package com.projetoCRUD.projeto_crud.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.projetoCRUD.projeto_crud.entities.Personagem;
import com.projetoCRUD.projeto_crud.services.PersonagemService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/personagem")
public class PersonagemController {
	
	private PersonagemService personagemService;
	
	public PersonagemController(PersonagemService personagemService) {
		this.personagemService = personagemService;
	}
	
	@Operation(
			summary="Busca de personagens",
			description="Retorna uma lista de personagens")
	@GetMapping
	public List<Personagem> findAll(){
		return personagemService.getAll();
	}
	
	@Operation(
			summary="Busca de personagens por ID",
			description="Retorna uma lista de personagens buscados por ID")
	@GetMapping(value = "/{id}")
	public Personagem procurarPorId(@PathVariable Long id) {
		Personagem response = personagemService.findThroughId(id);
		return response;
	}
	
	
	
	@Operation(
			summary="Cria de personagens",
			description="Cria um personagens com as informações passadas")
	@PostMapping
	public String criarPersonagem(@RequestBody Personagem jogador) {
		 personagemService.savePersonagem(jogador);
		return "Personagem criado com sucesso!";
	}
	
	@Operation(
			summary="Lista de personagens",
			description="Edita um personagens existente")
	@PutMapping(value = "/{id}")
	public String editarPersonagem(@PathVariable Long id, @RequestBody Personagem personagem) {
		personagemService.editarPersonagem(id, personagem);
		return "Personagem editado com sucesso!";
	}
	
	@Operation(
			summary="Deleção de personagens",
			description="Deleta personagens por ID")
	@DeleteMapping(value = "/{id}")
	public String excluirJogador(@PathVariable Long id) {
		personagemService.excluirJogador(id);
		return "Jogador excluído com sucesso!";
	}

	
	
}