package it.prova.chesstournament.web.api;

import it.prova.chesstournament.dto.UtenteDTO;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.security.SecurityUtil;
import it.prova.chesstournament.security.dto.UtenteInfoJWTResponseDTO;
import it.prova.chesstournament.service.utente.UtenteService;
import it.prova.chesstournament.web.api.exception.IdNotNullForInsertException;
import it.prova.chesstournament.web.api.exception.ObjectNotFoundException;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/utente")
public class UtenteController {

    private final UtenteService utenteService;
    private final SecurityUtil securityUtil;

    public UtenteController(UtenteService utenteService, SecurityUtil securityUtil) {
        this.utenteService = utenteService;
        this.securityUtil = securityUtil;
    }

    @GetMapping("/admin/utenti")
    public Set<UtenteDTO> getAllUtenti() {
        Set<Utente> set = utenteService.listAllUtenti().stream().collect(Collectors.toSet());
        return UtenteDTO.createSetDTOFromSet(set);
    }

    @GetMapping("/myProfile/userInfo")
    public ResponseEntity<UtenteInfoJWTResponseDTO> getUserInfo() {
        String username = securityUtil.getCurrentUsername();
        Utente utenteLoggato = utenteService.findByUsername(username);
        return ResponseEntity.ok(UtenteInfoJWTResponseDTO.buildDTOFromModel(utenteLoggato));
    }

    @GetMapping("/admin/utenti/{id}")
    public UtenteDTO findById(@PathVariable(value = "id", required = true) long id) {
        Utente utente = utenteService.caricaSingoloUtente(id);
        if (utente == null)
            throw new ObjectNotFoundException("Utente not found con id: " + id);
        return UtenteDTO.buildDTOFromModel(utente);
    }

    @PostMapping("/admin/utenti")
    public UtenteDTO createNew(@Valid @RequestBody UtenteDTO utenteDto) {
        if (utenteDto.getId() != null)
            throw new IdNotNullForInsertException("Non è ammesso fornire un id per la creazione");
        Utente utenteInserito = utenteService.inserisciNuovo(utenteDto.buildModelFromDTO(false, false, false));
        return UtenteDTO.buildDTOFromModel(utenteInserito);
    }

    @PutMapping("/admin/utenti/{id}")
    public UtenteDTO updateNew(@Valid @RequestBody UtenteDTO utenteDTO, @PathVariable Long id) {
        if (utenteService.caricaSingoloUtente(id) == null)
            throw new ObjectNotFoundException("Non esiste un utente con questo id.");
        Utente utenteModificato = utenteService.aggiorna(utenteDTO.buildModelFromDTO(true, true, true));
        return UtenteDTO.buildDTOFromModel(utenteModificato);
    }

    @PutMapping("/myProfile")
    public UtenteDTO updateNew(@RequestBody UtenteDTO utenteDTO) {
        Long id = securityUtil.getCurrentUserId();
        if (utenteService.caricaSingoloUtente(id) == null)
            throw new ObjectNotFoundException("Non esiste un utente con questo id.");
        utenteDTO.setId(id);
        Utente utenteModificato = utenteService.aggiorna(utenteDTO.buildModelFromDTO(false, false, false));
        return UtenteDTO.buildDTOFromModel(utenteModificato);
    }

    @PatchMapping("/admin/utenti/disabilita/{id}")
    public UtenteDTO disableUtente(@PathVariable Long id) {
        Utente utenteDaRimuovere = utenteService.caricaSingoloUtente(id);
        if (utenteDaRimuovere == null)
            throw new ObjectNotFoundException("Non esiste un utente con questo id.");
        utenteService.disabilita(utenteDaRimuovere);
        return UtenteDTO.buildDTOFromModel(utenteDaRimuovere);
    }

    @PatchMapping("/myProfile/delete")
    public void disableSelf() {
        Long id = securityUtil.getCurrentUserId();
        Utente utenteDaRimuovere = utenteService.caricaSingoloUtente(id);
        if (utenteDaRimuovere == null)
            throw new ObjectNotFoundException("Non esiste un utente con questo id.");
        utenteService.disabilita(utenteDaRimuovere);
    }


}
