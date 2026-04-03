package it.prova.chesstournament.repository.torneo;

import it.prova.chesstournament.model.Torneo;
import it.prova.chesstournament.model.Utente;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TorneoRepository extends CrudRepository<Torneo, Long>, CustomTorneoRepository {

   Torneo findByDenominazioneAndEloMinimo(String denominazione, Integer eloMinimo);

   boolean existsByDenominazioneAndEloMinimo(String denominazione, Integer eloMinimo);

   @Query("SELECT t from Torneo t WHERE t.utenteCreazione.id = :idCreatore")
    List<Torneo> findMyTournaments(@Param("idCreatore") Long id);

    @Query("SELECT t from Torneo t WHERE t.statoTorneo != it.prova.chesstournament.model.StatoTorneo.CONCLUSO AND :utente MEMBER OF t.partecipanti")
    Torneo findTorneoAttivo(@Param("utente") Utente utente);

}
