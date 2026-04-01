package it.prova.chesstournament.service;

import it.prova.chesstournament.model.Ruolo;
import it.prova.chesstournament.model.StatoUtente;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.repository.utente.UtenteRepository;
import it.prova.chesstournament.web.api.exception.ObjectNotFoundException;
import it.prova.chesstournament.web.api.exception.UsernameAlreadyExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class UtenteServiceImpl implements UtenteService {

	@Autowired
	private UtenteRepository repository;
	@Autowired
	private RuoloService ruoloService;
	@Autowired
	private PasswordEncoder passwordEncoder;


	public List<Utente> listAllUtenti() {
		return (List<Utente>) repository.findAll();
	}

	public Utente caricaSingoloUtente(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Utente caricaSingoloUtenteConRuoli(Long id) {
		return repository.findByIdConRuoli(id).orElse(null);
	}

	@Transactional
	public void aggiorna(Utente utenteInstance) {
		Utente utenteReloaded = repository.findById(utenteInstance.getId()).orElse(null);
		if (utenteReloaded == null)
			throw new RuntimeException("Elemento non trovato");
		repository.save(utenteReloaded);
	}

	@Transactional
	public Utente inserisciNuovo(Utente utenteDaRegistrare) {
		if(existsByUsername(utenteDaRegistrare.getUsername()))
			throw new UsernameAlreadyExistsException("Username già in uso.");
		Ruolo ruolo = ruoloService.cercaPerCodice(Ruolo.ROLE_PLAYER);
		Set<Ruolo> ruoli = new HashSet<>();
		ruoli.add(ruolo);
		utenteDaRegistrare.setStato(StatoUtente.ATTIVO);
		utenteDaRegistrare.setPassword(passwordEncoder.encode(utenteDaRegistrare.getPassword()));
		utenteDaRegistrare.setDataRegistrazione(LocalDate.now());
		utenteDaRegistrare.setEloRating(0);
		utenteDaRegistrare.setMontePremi(0.0);
		return repository.save(utenteDaRegistrare);
	}

	@Transactional
	public void rimuovi(Long idToRemove) {
		repository.deleteById(idToRemove);
	}

	@Transactional
	public void disabilita(Long id) {
		Utente utente = repository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Utente non trovato."));
		utente.setStato(StatoUtente.DISABILITATO);
	}

	@Transactional
	public void abilita(Long id) {
		Utente utente = repository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Utente non trovato."));
		utente.setStato(StatoUtente.ATTIVO);
	}

	public Utente eseguiAccesso(String username, String password) {
		return repository.findByUsernameAndPasswordAndStato(username, password, StatoUtente.ATTIVO);
	}

	public Utente findByUsernameAndPassword(String username, String password) {
		return repository.findByUsernameAndPassword(username, password);
	}

	public Utente findByUsername(String username) {
		return repository.findByUsername(username).orElse(null);
	}

	public boolean existsByUsername(String username) {
		return repository.existsByUsername(username);
	}

}
