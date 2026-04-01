package it.prova.chesstournament;

import it.prova.chesstournament.model.Ruolo;
import it.prova.chesstournament.model.StatoUtente;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.repository.ruolo.RuoloRepository;
import it.prova.chesstournament.repository.utente.UtenteRepository;
import it.prova.chesstournament.service.RuoloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@SpringBootApplication
public class ChesstournamentApplication implements CommandLineRunner {

    final private RuoloService ruoloService;
    final private UtenteRepository utenteRepository;
    final private PasswordEncoder passwordEncoder;

    public ChesstournamentApplication(RuoloService ruoloService, UtenteRepository utenteRepository, PasswordEncoder passwordEncoder) {
        this.ruoloService = ruoloService;
        this.utenteRepository = utenteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public static void main(String[] args) {
        SpringApplication.run(ChesstournamentApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        if(!ruoloService.esistePerCodice(Ruolo.ROLE_ADMIN))
            ruoloService.inserisciNuovo(new Ruolo("Administrator", Ruolo.ROLE_ADMIN));
        if(!ruoloService.esistePerCodice(Ruolo.ROLE_ORGANIZER))
            ruoloService.inserisciNuovo(new Ruolo("Administrator", Ruolo.ROLE_ORGANIZER));
        if(!ruoloService.esistePerCodice(Ruolo.ROLE_PLAYER))
            ruoloService.inserisciNuovo(new Ruolo("Administrator", Ruolo.ROLE_PLAYER));

        //CREO ADMIN SE NON ESISTE GIA'
        if (!utenteRepository.existsByUsername("admin")) {
            Utente admin = new Utente();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin"));
            admin.setNome("Albus");
            admin.setCognome("Silente");
            admin.setDataRegistrazione(LocalDate.now());
            admin.setEloRating(0);
            admin.setMontePremi(0.0);
            admin.setStato(StatoUtente.ATTIVO);
            Ruolo ruoloAdmin = ruoloService.cercaPerCodice("ROLE_ADMIN");
            admin.getRuoli().add(ruoloAdmin);
            utenteRepository.save(admin);
        }
    }

}
