package com.arcengtr.paoim5.mappers;

import com.arcengtr.paoim5.dtos.StableDTO;
import com.arcengtr.paoim5.models.Stable;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.WARN
)
public interface StableMapper {
    StableDTO toDto(Stable entity);
    Stable toEntity(StableDTO dto);
}
