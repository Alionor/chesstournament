package it.prova.chesstournament.web.api;

import it.prova.chesstournament.dto.TorneoDTO;
import it.prova.chesstournament.dto.UtenteDTO;
import it.prova.chesstournament.model.Torneo;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.security.SecurityUtil;
import it.prova.chesstournament.security.dto.UtenteInfoJWTResponseDTO;
import it.prova.chesstournament.service.torneo.TorneoService;
import it.prova.chesstournament.service.utente.UtenteService;
import it.prova.chesstournament.web.api.exception.IdNotNullForInsertException;
import it.prova.chesstournament.web.api.exception.ObjectNotFoundException;
import it.prova.chesstournament.web.api.exception.UpdateNotAllowedException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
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

    @GetMapping("/player/listTournaments")
    public Set<TorneoDTO> getAllTornei() {
        Set<Torneo> set = torneoService.listAll().stream().collect(Collectors.toSet());
        return TorneoDTO.createSetDTOFromSet(set);
    }

    @GetMapping("/listMyTournaments")
    public Set<TorneoDTO> getMyTournaments() {
        Set<Torneo> set = torneoService.listAllMyTournaments().stream().collect(Collectors.toSet());
        return TorneoDTO.createSetDTOFromSet(set);
    }

    @GetMapping("/player/{id}")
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

}
