package it.prova.chesstournament.dto;


public class UtenteImportoDTO {

    private String username;
    private String nome;
    private String cognome;
    private Double montePremi;

    public UtenteImportoDTO() {
    }

    public UtenteImportoDTO(Double montePremi, String cognome, String nome, String username) {
        this.montePremi = montePremi;
        this.cognome = cognome;
        this.nome = nome;
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public Double getMontePremi() {
        return montePremi;
    }

    public void setMontePremi(Double montePremi) {
        this.montePremi = montePremi;
    }
}
