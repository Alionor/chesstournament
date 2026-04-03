package it.prova.chesstournament.service.torneo;

import it.prova.chesstournament.dto.DeltaMontepremiDTO;
import it.prova.chesstournament.dto.UtenteImportoDTO;
import it.prova.chesstournament.dto.UtenteIscrittoDTO;
import it.prova.chesstournament.model.Torneo;
import java.util.List;

public interface TorneoService {

    public List<Torneo> listAll();

    public List<Torneo> listAllMyTournaments();

    public Torneo caricaSingoloTorneo(Long id);

    public Torneo aggiorna(Torneo torneo);

    public Torneo inserisciNuovo(Torneo torneoDaCreare);

    public void rimuovi(Torneo torneoDaEliminare);

    Torneo findTorneoByDescrizioneAndEloMinimo(String denominazione, Integer eloMinimo);

    boolean existsTorneoByDescrizioneAndEloMinimo(String denominazione, Integer eloMinimo);

    UtenteImportoDTO calcolaMontePremi(Double importo);

    Torneo getLastTorneoAttivo();

    void disiscrizioneDaTorneo();

    List<Torneo> listaTorneiPerDenominazione(String denominazione);

    UtenteIscrittoDTO iscrizione(Long id);

    public DeltaMontepremiDTO giocaPartita(Long id);

    }
