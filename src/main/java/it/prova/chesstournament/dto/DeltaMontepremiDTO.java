package it.prova.chesstournament.dto;

public class DeltaMontepremiDTO {

    Integer delta;
    Double montePremi;
    Integer eloRating;

    public DeltaMontepremiDTO(Integer delta, Double montePremi, Integer eloRating) {
        this.delta = delta;
        this.montePremi = montePremi;
        this.eloRating = eloRating;
    }

    public DeltaMontepremiDTO() {
    }

    public Integer getDelta() {
        return delta;
    }

    public void setDelta(Integer delta) {
        this.delta = delta;
    }

    public Double getMontePremi() {
        return montePremi;
    }

    public void setMontePremi(Double montePremi) {
        this.montePremi = montePremi;
    }

    public Integer getEloRating() {
        return eloRating;
    }

    public void setEloRating(Integer eloRating) {
        this.eloRating = eloRating;
    }
}
