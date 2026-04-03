package it.prova.chesstournament.web.api.exception;

public class YoureTooDumbException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public YoureTooDumbException(String message) {
		super(message);
	}
}
