package it.prova.chesstournament.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import it.prova.chesstournament.model.StatoTorneo;
import it.prova.chesstournament.model.Torneo;
import it.prova.chesstournament.model.Utente;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class TorneoDTO {

    private Long id;

    @NotBlank(message = "{denominazione.notblank}")
    private String denominazione;

    @NotNull(message = "{datacreazione.notblank}")
    private LocalDate dataCreazione = LocalDate.now();

    private StatoTorneo statoTorneo;

    @Min(0)
    private Integer eloMinimo = 0;

    @Min(0)
    private Double quotaIscrizione;

    @Min(2)
    private Integer maxGiocatori;

    @JsonIgnoreProperties(value = {"torneiCreati"})
    private UtenteDTONoTorneo utenteCreazione;
    @JsonIgnoreProperties(value = {"torneo"})
    private Set<UtenteDTONoTorneo> partecipanti = new HashSet<>();

    public TorneoDTO() {
    }

    public TorneoDTO(Long id, String denominazione, LocalDate dataCreazione, StatoTorneo statoTorneo, Integer eloMinimo, Double quotaIscrizione, Integer maxGiocatori) {
        this.id = id;
        this.denominazione = denominazione;
        this.dataCreazione = dataCreazione;
        this.statoTorneo = statoTorneo;
        this.eloMinimo = eloMinimo;
        this.quotaIscrizione = quotaIscrizione;
        this.maxGiocatori = maxGiocatori;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDenominazione() {
        return denominazione;
    }

    public void setDenominazione(String denominazione) {
        this.denominazione = denominazione;
    }

    public LocalDate getDataCreazione() {
        return dataCreazione;
    }

    public void setDataCreazione(LocalDate dataCreazione) {
        this.dataCreazione = dataCreazione;
    }

    public StatoTorneo getStatoTorneo() {
        return statoTorneo;
    }

    public void setStatoTorneo(StatoTorneo statoTorneo) {
        this.statoTorneo = statoTorneo;
    }

    public Integer getEloMinimo() {
        return eloMinimo;
    }

    public void setEloMinimo(Integer eloMinimo) {
        this.eloMinimo = eloMinimo;
    }

    public Double getQuotaIscrizione() {
        return quotaIscrizione;
    }

    public void setQuotaIscrizione(Double quotaIscrizione) {
        this.quotaIscrizione = quotaIscrizione;
    }

    public Integer getMaxGiocatori() {
        return maxGiocatori;
    }

    public void setMaxGiocatori(Integer maxGiocatori) {
        this.maxGiocatori = maxGiocatori;
    }

    public UtenteDTONoTorneo getUtenteCreazione() {
        return utenteCreazione;
    }

    public void setUtenteCreazione(UtenteDTONoTorneo utenteCreazione) {
        this.utenteCreazione = utenteCreazione;
    }

    public Set<UtenteDTONoTorneo> getPartecipanti() {
        return partecipanti;
    }

    public void setPartecipanti(Set<UtenteDTONoTorneo> partecipanti) {
        this.partecipanti = partecipanti;
    }

    public static TorneoDTO buildDTOFromModel(Torneo torneoModel) {
        TorneoDTO result = new TorneoDTO(torneoModel.getId(), torneoModel.getDenominazione(), torneoModel.getDataCreazione(),
                torneoModel.getStatoTorneo(), torneoModel.getEloMinimo(), torneoModel.getQuotaIscrizione(), torneoModel.getMaxGiocatori());
        if (torneoModel.getUtenteCreazione() != null) result.setUtenteCreazione(UtenteDTONoTorneo.buildDTOFromModel(torneoModel.getUtenteCreazione()));
        if (torneoModel.getPartecipanti() != null && !torneoModel.getPartecipanti().isEmpty())
            result.setPartecipanti(torneoModel.getPartecipanti().stream()
                    .map(utente -> UtenteDTONoTorneo.buildDTOFromModel(utente))
                    .collect(Collectors.toSet()));
        return result;
    }

    public Torneo buildModelFromDTO(boolean includeCreatore, boolean includePartecipanti) {
        Torneo result = new Torneo(
                this.id,
                this.denominazione,
                this.dataCreazione,
                this.statoTorneo,
                this.eloMinimo,
                this.quotaIscrizione,
                this.maxGiocatori
        );
        if (includeCreatore && this.utenteCreazione != null) {
            Utente creatore = new Utente();
            setUtenteCreazione(this.utenteCreazione);
            result.setUtenteCreazione(creatore);
        }
        if (includePartecipanti && this.partecipanti != null && !this.partecipanti.isEmpty())
        result.setPartecipanti(this.partecipanti.stream()
                .map(utente -> utente.buildModelFromDTO(false))
                .collect(Collectors.toSet()));
        return result;
    }

    public static Set<TorneoDTO> createSetDTOFromSet(Set<Torneo> torneoSet) {
        Set<TorneoDTO> result = new HashSet<>();
        torneoSet.stream().forEach(torneo -> {
            TorneoDTO torneoDto = buildDTOFromModel(torneo);
            result.add(torneoDto);
        });
        return result;
    }

}
