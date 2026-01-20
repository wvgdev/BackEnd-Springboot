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

@RestController
@RequestMapping("/personagem")
public class PersonagemController {
	
	private PersonagemService personagemService;
	
	public PersonagemController(PersonagemService personagemService) {
		this.personagemService = personagemService;
	}
	
	@GetMapping
	public List<Personagem> findAll(){
		return personagemService.getAll();
	}
	
	@GetMapping(value = "/{id}")
	public Personagem procurarPorId(@PathVariable Long id) {
		Personagem response = personagemService.findThroughId(id);
		return response;
	}
	
	
	
	@PostMapping
	public String criarPersonagem(@RequestBody Personagem jogador) {
		 personagemService.savePersonagem(jogador);
		return "Personagem criado com sucesso!";
	}
	
	@PutMapping(value = "/{id}")
	public String editarPersonagem(@PathVariable Long id, @RequestBody Personagem personagem) {
		personagemService.editarPersonagem(id, personagem);
		return "Personagem editado com sucesso!";
	}
	
	@DeleteMapping(value = "/{id}")
	public String excluirJogador(@PathVariable Long id) {
		personagemService.excluirJogador(id);
		return "Jogador excluído com sucesso!";
	}

	
	
}