package it.prova.chesstournament.dto;

public class UtenteIscrittoDTO {

    private TorneoDTO torneo;
    private String username;
    private Integer eloRating = 0;
    private Double montePremi;

    public UtenteIscrittoDTO(TorneoDTO torneo, String username, Integer eloRating, Double montePremi) {
        this.torneo = torneo;
        this.username = username;
        this.eloRating = eloRating;
        this.montePremi = montePremi;
    }

    public TorneoDTO getTorneo() {
        return torneo;
    }

    public void setTorneo(TorneoDTO torneo) {
        this.torneo = torneo;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Integer getEloRating() {
        return eloRating;
    }

    public void setEloRating(Integer eloRating) {
        this.eloRating = eloRating;
    }

    public Double getMontePremi() {
        return montePremi;
    }

    public void setMontePremi(Double montePremi) {
        this.montePremi = montePremi;
    }
}
