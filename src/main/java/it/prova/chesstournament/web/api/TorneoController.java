package it.prova.chesstournament.web.api;

import it.prova.chesstournament.dto.*;
import it.prova.chesstournament.model.Torneo;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.security.SecurityUtil;
import it.prova.chesstournament.security.dto.UtenteInfoJWTResponseDTO;
import it.prova.chesstournament.service.torneo.TorneoService;
import it.prova.chesstournament.service.utente.UtenteService;
import it.prova.chesstournament.web.api.exception.IdNotNullForInsertException;
import it.prova.chesstournament.web.api.exception.ObjectNotFoundException;
import it.prova.chesstournament.web.api.exception.SentValueNotValidException;
import it.prova.chesstournament.web.api.exception.UpdateNotAllowedException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tornei")
public class TorneoController {

    private final TorneoService torneoService;
    private final UtenteService utenteService;
    private final SecurityUtil securityUtil;

    public TorneoController(TorneoService torneoService, UtenteService utenteService, SecurityUtil securityUtil) {
        this.torneoService = torneoService;
        this.utenteService = utenteService;
        this.securityUtil = securityUtil;
    }

    @GetMapping("/play/listTournaments")
    public Set<TorneoDTO> getAllTornei() {
        Set<Torneo> set = torneoService.listAll().stream().collect(Collectors.toSet());
        return TorneoDTO.createSetDTOFromSet(set);
    }

    @GetMapping("/listMyTournaments")
    public Set<TorneoDTO> getMyTournaments() {
        Set<Torneo> set = torneoService.listAllMyTournaments().stream().collect(Collectors.toSet());
        return TorneoDTO.createSetDTOFromSet(set);
    }

    @GetMapping("/play/{id}")
    public TorneoDTO findById(@PathVariable(value = "id", required = true) long id) {
        Torneo torneo = torneoService.caricaSingoloTorneo(id);
        if (torneo == null)
            throw new ObjectNotFoundException("Torneo not found con id: " + id);
        return TorneoDTO.buildDTOFromModel(torneo);
    }

    @PostMapping
    public TorneoDTO createNew(@Valid @RequestBody TorneoDTO torneoDto) {
        if (torneoDto.getId() != null)
            throw new IdNotNullForInsertException("Non è ammesso fornire un id per la creazione");
        Torneo torneoDaInserire = torneoDto.buildModelFromDTO(false, false);
        return TorneoDTO.buildDTOFromModel(torneoService.inserisciNuovo(torneoDaInserire));
    }

    @PutMapping("/{id}")
    public TorneoDTO updateNew(@Valid @RequestBody TorneoDTO torneoDto, @PathVariable Long id) {
        Torneo torneoModificato = torneoService.aggiorna(torneoDto.buildModelFromDTO(false, false));
        return TorneoDTO.buildDTOFromModel(torneoModificato);
    }

    @DeleteMapping("/{id}")
    public TorneoDTO deleteTournament(@PathVariable Long id) {
        Torneo torneoDaEliminare = torneoService.caricaSingoloTorneo(id);
        torneoService.rimuovi(torneoDaEliminare);
        return TorneoDTO.buildDTOFromModel(torneoDaEliminare);
    }

    @PostMapping("/play/ricarica")
    public UtenteImportoDTO aggiungiMontePremi(@RequestBody Double importo) {
        if (!(importo instanceof Double)) throw new SentValueNotValidException("Devi inserire un valore numerico.");
        UtenteImportoDTO utenteNuovoImporto = torneoService.calcolaMontePremi(importo);
        return utenteNuovoImporto;
    }

    @GetMapping("/play/ultimo-torneo")
    public TorneoDTO trovaUltimoTorneoAttivo() {
/*        Torneo torneo = torneoService.getLastTorneoAttivo();
        TorneoDTO torneoDto = TorneoDTO.buildDTOFromModel(torneo);
        return torneoDto;*/
        return TorneoDTO.buildDTOFromModel(torneoService.getLastTorneoAttivo());
    }

    @DeleteMapping("/play/abbandona")
    public void abbandonaTorneo() {
        torneoService.disiscrizioneDaTorneo();
    }

    @GetMapping("/play/ricerca")
    public Set<TorneoDTO> ricercaTornei(@RequestParam(required = false) String denominazione) {
       Set<Torneo> tornei = torneoService.listaTorneiPerDenominazione(denominazione).stream().collect(Collectors.toSet());
        return TorneoDTO.createSetDTOFromSet(tornei);
    }

    @PostMapping("/play/iscriviti/{idTorneo}")
    public UtenteIscrittoDTO iscrizioneTorneo(@PathVariable Long idTorneo) {
        return torneoService.iscrizione(idTorneo);
    }

    @PostMapping("/play/gioca/{idTorneo}")
    public DeltaMontepremiDTO giocaTorneo(@PathVariable Long idTorneo) {
        return torneoService.giocaPartita(idTorneo);
    }



}
