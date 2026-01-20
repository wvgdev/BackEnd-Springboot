package com.projetoCRUD.projeto_crud.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.projetoCRUD.projeto_crud.entities.Jogador;
import com.projetoCRUD.projeto_crud.exceptions.NoSuchElementException;
import com.projetoCRUD.projeto_crud.repositories.JogadorRepositories;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class JogadorService {

	@Autowired
    private JogadorRepositories jogadorRepository;
	
	public JogadorService(JogadorRepositories jogadorRepository) {
		this.jogadorRepository = jogadorRepository;
	}

	//Procurando jogadores
    public List<Jogador> getAll() {
        return jogadorRepository.findAll();
    }
    
    //Procurando jogadores por ID
    public Jogador findThroughId(Long id) {
        Jogador jogador = jogadorRepository.findById(id).get();
        return jogador;
    }

    //Salvando o jogador
    public String saveJogador(Jogador jogador) {
        jogadorRepository.save(jogador);
        return "Jogador salvo com sucesso!";
    }
    
    //Editando jogador
    public String editarJogador(Long id, Jogador jogador) {
		Jogador jogadorAtual = jogadorRepository.findById(id).get();
		
		jogadorAtual.setNome(jogador.getNome());
		jogadorAtual.setPersonagem(jogador.getPersonagem());
		
		jogadorRepository.save(jogadorAtual);
		return "Jogador editado com sucesso!";
	}
      
    //Excluindo jogador
    public void excluirJogador(Long id) {
        Jogador jogador = jogadorRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Jogador não encontrado para exclusão!"));

        jogadorRepository.delete(jogador);
    }
    
    
}


