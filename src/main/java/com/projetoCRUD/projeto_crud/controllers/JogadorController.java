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
import com.projetoCRUD.projeto_crud.entities.Jogador;
import com.projetoCRUD.projeto_crud.services.JogadorService;

@RestController
@RequestMapping("/jogador")
public class JogadorController {
	
	private JogadorService jogadorService;
	
	public JogadorController(JogadorService jogadorService) {
		this.jogadorService = jogadorService;
	}
	
	@GetMapping
	public List<Jogador> findAll(){
		return jogadorService.getAll();
	}
	
	@GetMapping(value = "/{id}")
	public Jogador procurarPorId(@PathVariable Long id) {
		Jogador response = jogadorService.findThroughId(id);
		return response;
	}
	
	
	
	@PostMapping
	public String criarJogador(@RequestBody Jogador jogador) {
		 jogadorService.saveJogador(jogador);
		 return "Jogador criado com sucesso!";
		
	}
	
	@PutMapping(value = "/{id}")
	public String editarJogador(@PathVariable Long id, @RequestBody Jogador jogador) {
		jogadorService.editarJogador(id, jogador);
		return "Jogador editado com sucesso!";
		//return service.editarAluno(id, aluno);
	}
	
	@DeleteMapping(value = "/{id}")
	public String excluirJogador(@PathVariable Long id) {
		jogadorService.excluirJogador(id);
		return "Jogador excluído com sucesso!";
	}

	
	
}