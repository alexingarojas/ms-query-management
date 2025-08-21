package org.fraydev.querymanagement.shared;

import org.fraydev.querymanagement.application.dto.QueryHistoryDto;
import org.fraydev.querymanagement.domain.model.QueryHistory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper
public interface QueryHistoryDtoMapper {

    @Mapping(target = "id", source = "id")
    QueryHistory toDomain(QueryHistoryDto dto);

    @Mapping(target = "id", source = "id")
    QueryHistoryDto toDto(QueryHistory domain);
}
