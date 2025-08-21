package org.fraydev.querymanagement.infraestructure.adapter.output.mapper;

import org.fraydev.querymanagement.domain.model.QueryHistory;
import org.fraydev.querymanagement.infraestructure.persistence.QueryHistoryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface QueryHistoryEntityMapper {
    @Mapping(target = "id", source = "id")
    QueryHistoryEntity toEntity(QueryHistory queryHistory);

    @Mapping(target = "id", source = "id")
    QueryHistory toDomain(QueryHistoryEntity entity);
}
