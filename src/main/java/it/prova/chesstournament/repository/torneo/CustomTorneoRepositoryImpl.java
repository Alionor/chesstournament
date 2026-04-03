package it.prova.chesstournament.repository.torneo;

import io.micrometer.common.util.StringUtils;
import it.prova.chesstournament.model.Torneo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class CustomTorneoRepositoryImpl implements CustomTorneoRepository {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Torneo> findByExample(Torneo example) {
        StringBuilder queryBuilder = new StringBuilder("SELECT t FROM Torneo t");
        queryBuilder.append(" WHERE t.eloMinimo <= :eloMinimo");
        if (example.getStatoTorneo() != null) queryBuilder.append(" and t.statoTorneo = :statoTorneo");
        if (StringUtils.isNotEmpty(example.getDenominazione())) queryBuilder.append(" and t.denominazione like :denominazione");
        if (example.getQuotaIscrizione() != null)
            queryBuilder.append(" and t.quotaIscrizione = :quota");
        if (example.getUtenteCreazione() != null)
            queryBuilder.append(" and t.utenteCreazione.id = :idCreatore");

        TypedQuery<Torneo> query = entityManager.createQuery(queryBuilder.toString(), Torneo.class);
        query.setParameter("eloMinimo", example.getEloMinimo());
        if (example.getStatoTorneo() != null) query.setParameter("statoTorneo", example.getStatoTorneo());
        if (StringUtils.isNotEmpty(example.getDenominazione())) query.setParameter("denominazione", "%" + example.getDenominazione() + "%");
        if (example.getQuotaIscrizione() != null)
            query.setParameter("quota", example.getQuotaIscrizione());
        if (example.getUtenteCreazione() != null)
            query.setParameter("creatore", example.getUtenteCreazione().getId());

        return query.getResultList();
    }
}
