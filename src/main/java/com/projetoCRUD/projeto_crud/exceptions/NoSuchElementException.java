package com.projetoCRUD.projeto_crud.exceptions;

public class NoSuchElementException extends RuntimeException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NoSuchElementException() {
		super("Não foi possível concluir a ação! Favor contatar a central de atendimento.");
	}

	public NoSuchElementException(String message) {
        super(message);
    }
}
