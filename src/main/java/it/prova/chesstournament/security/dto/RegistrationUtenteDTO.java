package it.prova.chesstournament.security.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import it.prova.chesstournament.dto.TorneoDTO;
import it.prova.chesstournament.model.Ruolo;
import it.prova.chesstournament.model.StatoUtente;
import it.prova.chesstournament.model.Utente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class RegistrationUtenteDTO {

        private Long id;

        @NotBlank(message = "{username.notblank}")
        @Size(min = 3, max = 15, message = "Il valore inserito '${validatedValue}' deve essere lungo tra {min} e {max} caratteri")
        private String username;

        @NotBlank(message = "{password.notblank}")
        @Size(min = 8, max = 15, message = "Il valore inserito deve essere lungo tra {min} e {max} caratteri")
        private String password;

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

        @JsonIgnoreProperties(value = { "utenteCreazione" })
        private Set<TorneoDTO> torneiCreati = new HashSet<>();
        @JsonIgnoreProperties(value = { "partecipanti" })
        private TorneoDTO torneo;

        public RegistrationUtenteDTO() {
        }

        public RegistrationUtenteDTO(Long id, String username, String password, String nome, String cognome, LocalDate dataRegistrazione, Integer eloRating, Double montePremi, StatoUtente stato) {
            this.id = id;
            this.username = username;
            this.password = password;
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

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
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

        public Set<TorneoDTO> getTorneiCreati() {
            return torneiCreati;
        }

        public void setTorneiCreati(Set<TorneoDTO> torneiCreati) {
            this.torneiCreati = torneiCreati;
        }

        public TorneoDTO getTorneo() {
            return torneo;
        }

        public void setTorneo(TorneoDTO torneo) {
            this.torneo = torneo;
        }

        public Utente buildModelFromDTO(boolean includiRuoli, boolean includiTorneiCreati, boolean includiTorneo) {
            Utente result = new Utente(this.id, this.username, this.password, this.nome, this.cognome,
                    this.dataRegistrazione, this.eloRating, this.montePremi, this.stato);
            if (includiRuoli && ruoliIds != null)
                result.setRuoli(Arrays.asList(ruoliIds).stream().map(id -> new Ruolo(id)).collect(Collectors.toSet()));
            if (includiTorneiCreati && this.torneiCreati != null && !this.torneiCreati.isEmpty())
                result.setTorneiCreati(torneiCreati.stream().map(torneo -> torneo.buildModelFromDTO(false, false)).collect(Collectors.toSet()));
            if (includiTorneo && this.torneo != null)
                result.setTorneo(torneo.buildModelFromDTO(false, false));
            return result;
        }

        public static RegistrationUtenteDTO buildDTOFromModel(Utente utenteModel) {
            RegistrationUtenteDTO result = new RegistrationUtenteDTO(utenteModel.getId(), utenteModel.getUsername(), utenteModel.getPassword(), utenteModel.getNome(), utenteModel.getCognome(),
                    utenteModel.getDataRegistrazione(), utenteModel.getEloRating(), utenteModel.getMontePremi(), utenteModel.getStato());
            if (!utenteModel.getRuoli().isEmpty())
                result.ruoliIds = utenteModel.getRuoli().stream().map(r -> r.getId()).collect(Collectors.toList())
                        .toArray(new Long[] {});
            if (!utenteModel.getTorneiCreati().isEmpty())
                result.setTorneiCreati(TorneoDTO.createSetDTOFromSet(utenteModel.getTorneiCreati()));
            if (utenteModel.getTorneo() != null)
                result.setTorneo(TorneoDTO.buildDTOFromModel(utenteModel.getTorneo()));
            return result;
        }

        public static Set<RegistrationUtenteDTO> createSetDTOFromSet(Set<Utente> utenteSet) {
            Set<RegistrationUtenteDTO> result = new HashSet<>();
            utenteSet.stream().forEach(utente -> {
                RegistrationUtenteDTO utenteDto = buildDTOFromModel(utente);
                result.add(utenteDto);
            });
            return result;
        }

    }

