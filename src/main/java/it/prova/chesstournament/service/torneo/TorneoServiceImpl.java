package it.prova.chesstournament.service.torneo;

import it.prova.chesstournament.dto.DeltaMontepremiDTO;
import it.prova.chesstournament.dto.TorneoDTO;
import it.prova.chesstournament.dto.UtenteImportoDTO;
import it.prova.chesstournament.dto.UtenteIscrittoDTO;
import it.prova.chesstournament.model.*;
import it.prova.chesstournament.repository.torneo.TorneoRepository;
import it.prova.chesstournament.repository.utente.UtenteRepository;
import it.prova.chesstournament.security.SecurityUtil;
import it.prova.chesstournament.service.utente.UtenteService;
import it.prova.chesstournament.service.utente.UtenteServiceImpl;
import it.prova.chesstournament.web.api.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

import javax.naming.NotContextException;
import java.time.LocalDate;
import java.util.List;

@Service
public class TorneoServiceImpl implements TorneoService {

    final private UtenteRepository utenteRepository;
    final private UtenteService utenteService;
    final private TorneoRepository torneoRepository;
    final private SecurityUtil securityUtil;

    public TorneoServiceImpl(UtenteRepository utenteRepository, UtenteService utenteService, TorneoRepository torneoRepository, SecurityUtil securityUtil) {
        this.utenteRepository = utenteRepository;
        this.utenteService = utenteService;
        this.torneoRepository = torneoRepository;
        this.securityUtil = securityUtil;
    }


    public List<Torneo> listAll() {
        return (List<Torneo>) torneoRepository.findAll();
    }

    public List<Torneo> listAllMyTournaments() {
        return (List<Torneo>) torneoRepository.findMyTournaments(securityUtil.getCurrentUserId());
    }

    public Torneo caricaSingoloTorneo(Long id) {
        return torneoRepository.findById(id).orElse(null);
    }

    @Transactional
    public Torneo aggiorna(Torneo torneo) {
        if (securityUtil.isOrganiser() && securityUtil.getCurrentUserId() != torneo.getUtenteCreazione().getId())
            throw new UpdateNotAllowedException("Non puoi modificare un torneo di cui non sei l'organizzatore.");
        Torneo torneoRicaricato = torneoRepository.findById(torneo.getId()).orElse(null);
        if (torneoRicaricato == null)
            throw new ObjectNotFoundException("Torneo non trovato.");
        if (torneoRicaricato.getPartecipanti() != null &&
                !torneoRicaricato.getPartecipanti().isEmpty())
            throw new UpdateNotAllowedException("Non puoi modificare un torneo che abbia già dei partecipanti iscritti.");
        return torneoRepository.save(torneo);
    }

    @Transactional
    public Torneo inserisciNuovo(Torneo torneoDaCreare) {
        if (existsTorneoByDescrizioneAndEloMinimo(torneoDaCreare.getDenominazione(), torneoDaCreare.getEloMinimo()))
            throw new UsernameAlreadyExistsException("Denominazione ed elo minimo già presenti.");
        torneoDaCreare.setStatoTorneo(StatoTorneo.APERTO);
        torneoDaCreare.setUtenteCreazione(utenteRepository.findById(securityUtil.getCurrentUserId()).orElse(null));
        torneoDaCreare.setDataCreazione(LocalDate.now());
        return torneoRepository.save(torneoDaCreare);
    }

    @Transactional
    public void rimuovi(Torneo torneoDaEliminare) {
        if (securityUtil.isOrganiser() && securityUtil.getCurrentUserId() != torneoDaEliminare.getUtenteCreazione().getId())
            throw new RoleException("Non puoi eliminare un torneo se non sei l'organizzatore o l'admin.");
        if (torneoDaEliminare.getPartecipanti() != null &&
                !torneoDaEliminare.getPartecipanti().isEmpty())
            throw new DeleteNotAllowedException("Non puoi eliminare un torneo con dei partecipanti iscritti.");
        torneoRepository.delete(torneoDaEliminare);
    }

    public Torneo findTorneoByDescrizioneAndEloMinimo(String denominazione, Integer eloMinimo) {
        return torneoRepository.findByDenominazioneAndEloMinimo(denominazione, eloMinimo);
    }

    public boolean existsTorneoByDescrizioneAndEloMinimo(String denominazione, Integer eloMinimo) {
        return torneoRepository.existsByDenominazioneAndEloMinimo(denominazione, eloMinimo);
    }

    @Transactional
    public UtenteImportoDTO calcolaMontePremi(Double importo) {
        String username = securityUtil.getCurrentUsername();
        Utente utente = utenteService.findByUsername(username);
        if (utente == null) throw new ObjectNotFoundException("Utente non trovato.");
        Double sommaImporto = utente.getMontePremi() + importo;
        utente.setMontePremi(sommaImporto);
        UtenteImportoDTO utenteNuovoImporto = new UtenteImportoDTO();
        utenteNuovoImporto.setNome(utente.getNome());
        utenteNuovoImporto.setCognome(utente.getCognome());
        utenteNuovoImporto.setUsername(utente.getUsername());
        utenteNuovoImporto.setMontePremi(sommaImporto);
        return utenteNuovoImporto;
    }

    public Torneo getLastTorneoAttivo() {
        String username = securityUtil.getCurrentUsername();
        Utente utente = utenteService.findByUsername(username);
        if (utente == null) throw new ObjectNotFoundException("Utente non trovato.");
        Torneo torneo = torneoRepository.findTorneoAttivo(utente);
        if (torneo == null) throw new NoContentException("Non sei iscritto ad alcun torneo attivo.");
        return torneo;
    }

    @Transactional
    public void disiscrizioneDaTorneo() {
        String username = securityUtil.getCurrentUsername();
        Long id = securityUtil.getCurrentUserId();
        Torneo torneo = getLastTorneoAttivo();
        Utente utente = utenteService.findByUsername(username);
        utente.setTorneo(null);
        torneo.getPartecipanti().removeIf(partecipante -> partecipante.getId().equals(id));
    }

    public List<Torneo> listaTorneiPerDenominazione(String denominazione) {
        String username = securityUtil.getCurrentUsername();
        Utente curr = utenteRepository.findByUsername(username).orElseThrow(() -> new ObjectNotFoundException("Utente non trovato."));
        Integer eloRating = curr.getEloRating();
        Torneo torneo = new Torneo();
        torneo.setDenominazione(denominazione);
        torneo.setEloMinimo(eloRating);
        return torneoRepository.findByExample(torneo);
    }

    @Transactional
    public UtenteIscrittoDTO iscrizione(Long id) {
        Torneo torneo = torneoRepository.findById(id).orElseThrow(() -> new ObjectNotFoundException("Torneo non trovato."));
        String username = securityUtil.getCurrentUsername();
        Utente curr = utenteRepository.findByUsernameEager(username).orElseThrow(() -> new ObjectNotFoundException("Utente non trovato."));
        if (curr.getTorneo() != null && !curr.getTorneo().getStatoTorneo().equals(StatoTorneo.CONCLUSO))
            throw new AlreadySignedInException("Non puoi iscriverti a un torneo se sei già iscritto a un torneo non concluso.");
        if (curr.getMontePremi() != null && curr.getMontePremi() < torneo.getQuotaIscrizione())
            throw new YoureTooPoorException("Non puoi iscriverti a un torneo se il tuo montepremi è minore della quota di iscrizione del torneo.");
        if (curr.getEloRating() != null && curr.getEloRating() < torneo.getEloMinimo())
            throw new YoureTooDumbException("Non puoi iscriverti a un torneo se il tuo elo rating è minore dell'elo minimo del torneo.");
        curr.setTorneo(torneo);
        UtenteIscrittoDTO nuovoIscritto = new UtenteIscrittoDTO(TorneoDTO.buildDTOFromModel(torneo), username, curr.getEloRating(), curr.getMontePremi());
        return nuovoIscritto;
    }

    private DeltaMontepremiDTO simulazionePartita(Double montePremi, Integer eloRating) {
        double esito = Math.random();
        // 0.00 - 0.33 => sconfitta
        // 0.33 - 0.66 => patta
        // 0.66 - 1.00 => vittoria
        int somma = (int) (Math.random() * 500);
        int delta;
        if (esito < 0.33) {
            delta = -somma; // sconfitta
        } else if (esito < 0.66) {
            delta = 0; // patta
        } else {
            delta = somma; // vittoria
        }
        montePremi = montePremi + delta;
        eloRating = eloRating + 5; // incremento fisso ad ogni partita
        DeltaMontepremiDTO result = new DeltaMontepremiDTO(delta, montePremi, eloRating);
        return result;
    }

    @Transactional
    public DeltaMontepremiDTO giocaPartita(Long id) {
        if (getLastTorneoAttivo().getId() != id)
            throw new NotInTheSameTournamentException("Il torneo a cui stai partecipando non contiene questa partita.");
        String username = securityUtil.getCurrentUsername();
        Utente curr = utenteRepository.findByUsername(username).orElseThrow(() -> new ObjectNotFoundException("Utente non trovato."));
        if (curr.getMontePremi() < 0) throw new InsufficientCreditException("Credito insufficiente.");
        DeltaMontepremiDTO result = simulazionePartita(curr.getMontePremi(), curr.getEloRating());
        curr.setEloRating(result.getEloRating());
        return result;
    }


}

