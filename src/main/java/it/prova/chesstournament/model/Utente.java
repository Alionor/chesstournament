package it.prova.chesstournament.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "utente")
public class Utente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	@Column(name = "username", nullable = false, unique = true)
	private String username;
	@Column(name = "password", nullable = false)
	private String password;
	@Column(name = "nome", nullable = false)
	private String nome;
	@Column(name = "cognome", nullable = false)
	private String cognome;
	@Column(name = "dataregistrazione")
	private LocalDate dataRegistrazione = LocalDate.now();
	@Column(name = "elorating")
	private Integer eloRating = 0;
	@Column(name = "montepremi")
	private Double montePremi = 0.0;

	@Enumerated(EnumType.STRING)
	private StatoUtente stato;

	@ManyToMany
	@JoinTable(name = "utente_ruolo", joinColumns = @JoinColumn(name = "utente_id", referencedColumnName = "ID"), inverseJoinColumns = @JoinColumn(name = "ruolo_id", referencedColumnName = "ID"))
	private Set<Ruolo> ruoli = new HashSet<>(0);

	@OneToMany(fetch = FetchType.LAZY, mappedBy = "utenteCreazione")
	private Set<Torneo> torneiCreati;
	@ManyToOne
	@JoinColumn(name = "torneo_id")
	private Torneo torneo;


	public Utente() {
	}

	public Utente(Long id, String username, String password, String nome, String cognome, LocalDate dataRegistrazione, Integer eloRating, Double montePremi, StatoUtente stato) {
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

	public Utente(Long id, String username, String nome, String cognome, LocalDate dataRegistrazione, Integer eloRating, Double montePremi, StatoUtente stato) {
		this.id = id;
		this.username = username;
		this.nome = nome;
		this.cognome = cognome;
		this.dataRegistrazione = dataRegistrazione;
		this.eloRating = eloRating;
		this.montePremi = montePremi;
		this.stato = stato;
	}

	public Utente(String username, String password, String nome, String cognome) {
		this.username = username;
		this.password = password;
		this.nome = nome;
		this.cognome = cognome;
	}

	public Utente(String username, String nome, String cognome, LocalDate dataRegistrazione, Integer eloRating, Double montePremi, StatoUtente stato) {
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

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Set<Ruolo> getRuoli() {
		return ruoli;
	}

	public void setRuoli(Set<Ruolo> ruoli) {
		this.ruoli = ruoli;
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

	public StatoUtente getStato() {
		return stato;
	}

	public void setStato(StatoUtente stato) {
		this.stato = stato;
	}

	public boolean isAdmin() {
		for (Ruolo ruoloItem : ruoli) {
			if (ruoloItem.getCodice().equals(Ruolo.ROLE_ADMIN))
				return true;
		}
		return false;
	}

	public boolean isAttivo() {
		return this.stato != null && this.stato.equals(StatoUtente.ATTIVO);
	}

	public boolean isDisabilitato() {
		return this.stato != null && this.stato.equals(StatoUtente.DISABILITATO);
	}

	public LocalDate getDataRegistrazione() {
		return dataRegistrazione;
	}

	public void setDataRegistrazione(LocalDate dataRegistrazione) {
		this.dataRegistrazione = dataRegistrazione;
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

	public Torneo getTorneo() {
		return torneo;
	}

	public void setTorneo(Torneo torneo) {
		this.torneo = torneo;
	}

	public Set<Torneo> getTorneiCreati() {
		return torneiCreati;
	}

	public void setTorneiCreati(Set<Torneo> torneiCreati) {
		this.torneiCreati = torneiCreati;
	}
}
