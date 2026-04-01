package it.prova.chesstournament.web.api;

import it.prova.chesstournament.dto.UtenteDTO;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.security.SecurityUtil;
import it.prova.chesstournament.security.dto.UtenteInfoJWTResponseDTO;
import it.prova.chesstournament.service.UtenteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/play")
public class UtenteController {

    private final UtenteService utenteService;
    private final SecurityUtil securityUtil;

    public UtenteController(UtenteService utenteService, SecurityUtil securityUtil) {
        this.utenteService = utenteService;
        this.securityUtil = securityUtil;
    }

    @GetMapping
    public Set<UtenteDTO> getAllUtenti() {
        Set<Utente> set = utenteService.listAllUtenti().stream().collect(Collectors.toSet());
        return UtenteDTO.createSetDTOFromSet(set);
    }

    @GetMapping(value = "/userInfo")
    public ResponseEntity<UtenteInfoJWTResponseDTO> getUserInfo() {
        String username = securityUtil.getCurrentUsername();
        Utente utenteLoggato = utenteService.findByUsername(username);
        return ResponseEntity.ok(UtenteInfoJWTResponseDTO.buildDTOFromModel(utenteLoggato));
    }


}
