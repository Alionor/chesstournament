package it.prova.chesstournament.service.torneo;

import it.prova.chesstournament.model.*;
import it.prova.chesstournament.repository.torneo.TorneoRepository;
import it.prova.chesstournament.repository.utente.UtenteRepository;
import it.prova.chesstournament.security.SecurityUtil;
import it.prova.chesstournament.web.api.exception.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class TorneoServiceImpl implements TorneoService {

    final private UtenteRepository utenteRepository;
    final private TorneoRepository torneoRepository;
    final private SecurityUtil securityUtil;

    public TorneoServiceImpl(UtenteRepository utenteRepository, TorneoRepository torneoRepository, SecurityUtil securityUtil) {
        this.utenteRepository = utenteRepository;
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
}

