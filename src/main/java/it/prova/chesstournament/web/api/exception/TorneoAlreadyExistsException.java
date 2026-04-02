package it.prova.chesstournament.web.api.exception;

public class TorneoAlreadyExistsException extends RuntimeException {
    public TorneoAlreadyExistsException(String message) {
        super(message);
    }
}
