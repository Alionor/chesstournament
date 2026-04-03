package it.prova.chesstournament.web.api.exception;

public class NotInTheSameTournamentException extends RuntimeException {
    public NotInTheSameTournamentException(String message) {
        super(message);
    }
}
