package it.prova.chesstournament.repository.torneo;

import it.prova.chesstournament.model.Torneo;

import java.util.List;

public interface CustomTorneoRepository {

    List<Torneo> findByExample(Torneo example);

}
