package it.prova.chesstournament.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "torneo")
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "denominazione", nullable = false)
    private String denominazione;
    @Column(name = "dataCreazione")
    private LocalDate dataCreazione = LocalDate.now();
    @Column(name = "stato")
    private StatoTorneo statoTorneo;
    @Check(constraints = "elominimo >= 0")
    @Column(name = "elominimo")
    private Integer eloMinimo;
    @Check(constraints = "quotaiscrizione >= 0")
    @Column(name = "quotaiscrizione")
    private Double quotaIscrizione;
    @Check(constraints = "quotaiscrizione >= 2")
    @Column(name = "maxgiocatori")
    private Integer maxGiocatori;

    @ManyToOne
    @JoinColumn(name = "utentecreazione_id")
    private Utente utenteCreazione;
    @OneToMany(fetch = FetchType.LAZY, mappedBy = "torneo")
    private Set<Utente> partecipanti;

    public Torneo() {
    }

    public Torneo(Long id, String denominazione, LocalDate dataCreazione, StatoTorneo statoTorneo, Integer eloMinimo, Double quotaIscrizione, Integer maxGiocatori, Utente utenteCreazione) {
        this.id = id;
        this.denominazione = denominazione;
        this.dataCreazione = dataCreazione;
        this.statoTorneo = statoTorneo;
        this.eloMinimo = eloMinimo;
        this.quotaIscrizione = quotaIscrizione;
        this.maxGiocatori = maxGiocatori;
        this.utenteCreazione = utenteCreazione;
    }

    public Torneo(Long id, String denominazione, LocalDate dataCreazione, StatoTorneo statoTorneo, Integer eloMinimo, Double quotaIscrizione, Integer maxGiocatori) {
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

    public void setDenominazione(String demominazione) {
        this.denominazione = demominazione;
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

    public Utente getUtenteCreazione() {
        return utenteCreazione;
    }

    public void setUtenteCreazione(Utente utenteCreazione) {
        this.utenteCreazione = utenteCreazione;
    }

    public Set<Utente> getPartecipanti() {
        return partecipanti;
    }

    public void setPartecipanti(Set<Utente> partecipanti) {
        this.partecipanti = partecipanti;
    }
}