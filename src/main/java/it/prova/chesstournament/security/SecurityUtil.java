package it.prova.chesstournament.security;

import it.prova.chesstournament.model.Ruolo;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.repository.utente.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class SecurityUtil {

    @Autowired
    private UtenteRepository utenteRepository;

    /**
     * Restituisce true se l'utente autenticato ha ruolo ADMIN o ORGANISER
     */
    public boolean isAdmin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) return false;

        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(Ruolo.ROLE_ADMIN));
    }

    public boolean isOrganiser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) return false;

        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(Ruolo.ROLE_ORGANIZER));
    }

    public boolean isPlayer() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) return false;

        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals(Ruolo.ROLE_PLAYER));
    }

    /**
     * Restituisce lo username dell'utente autenticato
     */
    public String getCurrentUsername() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) return null;

        return authentication.getName();
    }

    public Long getCurrentUserId() {
        String username = getCurrentUsername();
        Utente utente = utenteRepository.findByUsername(username).orElse(null);
        if (utente != null)
            return utente.getId();
        else
            return null;
    }
}