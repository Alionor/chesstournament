package it.prova.chesstournament.service.utente;

import it.prova.chesstournament.model.Utente;

import java.util.List;

public interface UtenteService {

	public List<Utente> listAllUtenti();

	public Utente caricaSingoloUtente(Long id);

	public Utente caricaSingoloUtenteConRuoli(Long id);

	public Utente aggiorna(Utente utenteInstance);

	public Utente inserisciNuovo(Utente utenteDaRegistrare);

	public void rimuovi(Long idToRemove);

	void disabilita(Utente utenteDaRimuovere);

	void abilita(Utente utenteDaRimuovere);

	public Utente findByUsernameAndPassword(String username, String password);

	public Utente eseguiAccesso(String username, String password);

	public Utente findByUsername(String username);

	public boolean existsByUsername(String username);

}
