package it.prova.chesstournament.web.api.exception;

public class DeleteNotAllowedException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public DeleteNotAllowedException(String message) {
		super(message);
	}
}
