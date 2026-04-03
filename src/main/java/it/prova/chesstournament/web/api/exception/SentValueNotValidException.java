package it.prova.chesstournament.web.api.exception;

public class SentValueNotValidException extends RuntimeException {
    public SentValueNotValidException(String message) {
        super(message);
    }
}
