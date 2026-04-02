package it.prova.chesstournament.repository.torneo;

import it.prova.chesstournament.model.Torneo;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TorneoRepository extends CrudRepository<Torneo, Long> {

   Torneo findByDenominazioneAndEloMinimo(String denominazione, Integer eloMinimo);

   boolean existsByDenominazioneAndEloMinimo(String denominazione, Integer eloMinimo);

   @Query("SELECT t from Torneo t WHERE t.utenteCreazione.id = :idCreatore")
    List<Torneo> findMyTournaments(@Param("idCreatore") Long id);

}
