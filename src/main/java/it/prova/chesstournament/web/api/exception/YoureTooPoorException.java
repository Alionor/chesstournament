package it.prova.chesstournament.web.api.exception;

public class YoureTooPoorException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public YoureTooPoorException(String message) {
		super(message);
	}
}
