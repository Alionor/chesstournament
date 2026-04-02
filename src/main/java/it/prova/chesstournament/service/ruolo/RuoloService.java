package it.prova.chesstournament.service.ruolo;

import it.prova.chesstournament.model.Ruolo;

import java.util.List;

public interface RuoloService {
	public List<Ruolo> listAll();

	public Ruolo caricaSingoloElemento(Long id);

	public void aggiorna(Ruolo ruoloInstance);

	public void inserisciNuovo(Ruolo ruoloInstance);

	public void rimuovi(Long idToRemove);

	public Ruolo cercaPerCodice(String codice);

	boolean esistePerCodice(String codice);

}
