package it.prova.chesstournament.web.api.exception;

public class AlreadySignedInException extends RuntimeException {
    public AlreadySignedInException(String message) {
        super(message);
    }
}
