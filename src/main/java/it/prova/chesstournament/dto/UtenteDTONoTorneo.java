package it.prova.chesstournament.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import it.prova.chesstournament.model.Ruolo;
import it.prova.chesstournament.model.StatoUtente;
import it.prova.chesstournament.model.Utente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class UtenteDTONoTorneo {

    private Long id;

    @NotBlank(message = "{username.notblank}")
    @Size(min = 3, max = 15, message = "Il valore inserito '${validatedValue}' deve essere lungo tra {min} e {max} caratteri")
    private String username;

    @NotBlank(message = "{nome.notblank}")
    private String nome;

    @NotBlank(message = "{cognome.notblank}")
    private String cognome;

    @NotNull(message = "{dataregistrazione.notnull}")
    private LocalDate dataRegistrazione;

    private StatoUtente stato;

    private Integer eloRating = 0;

    private Double montePremi;

    private Long[] ruoliIds;

    public UtenteDTONoTorneo() {
    }

    public UtenteDTONoTorneo(Long id, String username, String nome, String cognome, LocalDate dataRegistrazione, Integer eloRating, Double montePremi, StatoUtente stato) {
        this.id = id;
        this.username = username;
        this.nome = nome;
        this.cognome = cognome;
        this.dataRegistrazione = dataRegistrazione;
        this.eloRating = eloRating;
        this.montePremi = montePremi;
        this.stato = stato;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDate getDataRegistrazione() {
        return dataRegistrazione;
    }

    public void setDataRegistrazione(LocalDate dataRegistrazione) {
        this.dataRegistrazione = dataRegistrazione;
    }

    public StatoUtente getStato() {
        return stato;
    }

    public void setStato(StatoUtente stato) {
        this.stato = stato;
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

    public Long[] getRuoliIds() {
        return ruoliIds;
    }

    public void setRuoliIds(Long[] ruoliIds) {
        this.ruoliIds = ruoliIds;
    }

    public Utente buildModelFromDTO(boolean includiRuoli) {
        Utente result = new Utente(this.id, this.username, this.nome, this.cognome,
                this.dataRegistrazione, this.eloRating, this.montePremi, this.stato);
        if (includiRuoli && ruoliIds != null)
            result.setRuoli(Arrays.asList(ruoliIds).stream().map(id -> new Ruolo(id)).collect(Collectors.toSet()));
        return result;
    }

    public static UtenteDTONoTorneo buildDTOFromModel(Utente utenteModel) {
        UtenteDTONoTorneo result = new UtenteDTONoTorneo(utenteModel.getId(), utenteModel.getUsername(), utenteModel.getNome(), utenteModel.getCognome(),
                utenteModel.getDataRegistrazione(), utenteModel.getEloRating(), utenteModel.getMontePremi(), utenteModel.getStato());
        if (utenteModel.getRuoli() != null && !utenteModel.getRuoli().isEmpty())
            result.ruoliIds = utenteModel.getRuoli().stream().map(r -> r.getId()).collect(Collectors.toList())
                    .toArray(new Long[] {});
        return result;
    }

    public static Set<UtenteDTONoTorneo> createSetDTOFromSet(Set<Utente> utenteSet) {
        Set<UtenteDTONoTorneo> result = new HashSet<>();
        utenteSet.stream().forEach(utente -> {
            UtenteDTONoTorneo utenteDto = buildDTOFromModel(utente);
            result.add(utenteDto);
        });
        return result;
    }

}
