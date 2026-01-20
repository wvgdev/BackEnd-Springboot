package com.projetoCRUD.projeto_crud.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.projetoCRUD.projeto_crud.entities.Personagem;
import com.projetoCRUD.projeto_crud.repositories.PersonagemRepositories;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PersonagemService {

	@Autowired
    private PersonagemRepositories personagemRepository;
	
	public PersonagemService(PersonagemRepositories personagemRepository) {
		this.personagemRepository = personagemRepository;
	}

	//Procurando Personagens
    public List<Personagem> getAll() {
        return personagemRepository.findAll();
    }
    
    //Procurando Personagens por ID
    public Personagem findThroughId(Long id) {
		return personagemRepository.findById(id).get();
	}

    //Salvando o Personagem
    public String savePersonagem(Personagem personagem) {
    	personagemRepository.save(personagem);
        return "Personagem salvo com sucesso!";
    }
    
    //Editando Personagem
    public String editarPersonagem(Long id, Personagem personagem) {
    	Personagem personagemAtual = personagemRepository.findById(id).get();
		
    	personagemAtual.setNome(personagem.getNome());
    	personagemAtual.setJogadores(personagem.getJogadores());
		
		personagemRepository.save(personagemAtual);
		return "Personagem editado com sucesso!";
	}
      
    //Excluindo Personagem
    public void excluirJogador(Long id) {
		Personagem aluno = personagemRepository.findById(id).get();
		personagemRepository.delete(aluno);
	}
    
    
}


