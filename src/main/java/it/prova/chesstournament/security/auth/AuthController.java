package it.prova.chesstournament.security.auth;

import it.prova.chesstournament.dto.UtenteDTO;
import it.prova.chesstournament.model.Ruolo;
import it.prova.chesstournament.model.StatoUtente;
import it.prova.chesstournament.model.Utente;
import it.prova.chesstournament.repository.utente.UtenteRepository;
import it.prova.chesstournament.security.JWTUtil;
import it.prova.chesstournament.security.dto.RegistrationUtenteDTO;
import it.prova.chesstournament.security.dto.UtenteAuthDTO;
import it.prova.chesstournament.service.RuoloService;
import it.prova.chesstournament.service.UtenteService;
import it.prova.chesstournament.web.api.exception.UsernameAlreadyExistsException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final JWTUtil jwtUtil;
	private final AuthenticationManager authManager;
	private final UtenteService utenteService;
	private final RuoloService ruoloService;

	public AuthController(JWTUtil jwtUtil, AuthenticationManager authManager, UtenteService utenteService, RuoloService ruoloService) {
		this.jwtUtil = jwtUtil;
		this.authManager = authManager;
		this.utenteService = utenteService;
		this.ruoloService = ruoloService;
	}

	@PostMapping("/login")
	public Map<String, Object> loginHandler(@RequestBody UtenteAuthDTO body) {
		try {
			// Creating the Authentication Token which will contain the credentials for
			// authenticating
			// This token is used as input to the authentication process
			UsernamePasswordAuthenticationToken authInputToken = new UsernamePasswordAuthenticationToken(
					body.getUsername(), body.getPassword());

			// Authenticating the Login Credentials
			authManager.authenticate(authInputToken);

			// Se siamo qui posso tranquillamente generare il JWT Token
			String token = jwtUtil.generateToken(body.getUsername());

			// Respond with the JWT
			return Collections.singletonMap("jwt-token", token);
		} catch (AuthenticationException authExc) {
			// Auhentication Failed
			throw new RuntimeException("Invalid Login Credentials");
		}
	}

	@PostMapping("/register")
	public RegistrationUtenteDTO registerHandler(@RequestBody RegistrationUtenteDTO utenteDaRegistrare) {
		try {
			Utente utenteRegistrato = utenteService.inserisciNuovo(utenteDaRegistrare.buildModelFromDTO(true, false, false));
			return RegistrationUtenteDTO.buildDTOFromModel(utenteRegistrato);
		} catch (AuthenticationException authExc) {
			throw new RuntimeException("Invalid Registration");
		}
	}

}
