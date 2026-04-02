package it.prova.chesstournament.web.api.exception;

public class UpdateNotAllowedException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public UpdateNotAllowedException(String message) {
		super(message);
	}
}
