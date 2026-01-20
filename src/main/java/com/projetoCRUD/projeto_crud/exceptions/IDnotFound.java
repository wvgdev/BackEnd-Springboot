package com.projetoCRUD.projeto_crud.exceptions;

public class IDnotFound extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public IDnotFound() {
		super("Jogador não encontrado!");
	}

	public IDnotFound(String message) {
        super(message);
    }
}