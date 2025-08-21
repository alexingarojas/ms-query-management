package org.fraydev.querymanagement.infraestructure.adapter.output;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.fraydev.querymanagement.domain.model.QueryHistory;
import org.fraydev.querymanagement.domain.port.out.QueryHistoryRepository;
import org.fraydev.querymanagement.infraestructure.adapter.output.mapper.QueryHistoryEntityMapper;
import org.fraydev.querymanagement.infraestructure.persistence.QueryHistoryEntity;

import java.time.LocalDate;
import java.util.List;

@ApplicationScoped
@Transactional
public class QueryHistoryRepositoryPanache implements QueryHistoryRepository {

    @Inject
    QueryHistoryEntityMapper queryHistoryEntityMapper;

    @Override
    public QueryHistory saveQueryHistory(QueryHistory queryHistory){
        QueryHistoryEntity entity = queryHistoryEntityMapper.toEntity(queryHistory);
        entity.persist();
        return queryHistoryEntityMapper.toDomain(entity);
    };

    @Override
    public List<QueryHistory> findAllByDni(String dni){
        List<QueryHistoryEntity> entities = QueryHistoryEntity.list("dni", dni);
        List<QueryHistory> result = entities.stream()
                .map(queryHistoryEntityMapper::toDomain)
                .toList();

        return result;
    };

    @Override
    public int countByDniAndDate(String dni, LocalDate date) {
        return (int) QueryHistoryEntity.count("dni = ?1 and requestDate >= ?2 and requestDate < ?3",
                dni,
                date.atStartOfDay(),
                date.plusDays(1).atStartOfDay());
    }

}
