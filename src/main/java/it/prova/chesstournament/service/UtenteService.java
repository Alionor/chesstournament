package it.prova.chesstournament.service;

import it.prova.chesstournament.model.Utente;

import java.util.List;

public interface UtenteService {

	public List<Utente> listAllUtenti();

	public Utente caricaSingoloUtente(Long id);

	public Utente caricaSingoloUtenteConRuoli(Long id);

	public void aggiorna(Utente utenteInstance);

	public Utente inserisciNuovo(Utente utenteDaRegistrare);

	public void rimuovi(Long idToRemove);

	void disabilita(Long id);

	void abilita(Long id);

	public Utente findByUsernameAndPassword(String username, String password);

	public Utente eseguiAccesso(String username, String password);

	public Utente findByUsername(String username);

	public boolean existsByUsername(String username);

}
