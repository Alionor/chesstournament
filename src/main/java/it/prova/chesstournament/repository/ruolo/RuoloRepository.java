package it.prova.chesstournament.repository.ruolo;

import it.prova.chesstournament.model.Ruolo;
import org.springframework.data.repository.CrudRepository;

public interface RuoloRepository extends CrudRepository<Ruolo, Long> {
	Ruolo findByCodice(String codice);
	boolean existsByCodice(String codice);
}
