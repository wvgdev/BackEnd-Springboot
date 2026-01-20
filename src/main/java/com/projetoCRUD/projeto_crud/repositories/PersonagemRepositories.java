package com.projetoCRUD.projeto_crud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.projetoCRUD.projeto_crud.entities.Personagem;


@Repository
public interface 	PersonagemRepositories extends JpaRepository<Personagem, Long>{
	
}
