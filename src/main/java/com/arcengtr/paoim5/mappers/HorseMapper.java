package com.arcengtr.paoim5.mappers;

import com.arcengtr.paoim5.dtos.HorseDTO;
import com.arcengtr.paoim5.models.Horse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.WARN
)
public interface HorseMapper {
    @Mapping(source = "stable.id", target = "stableId")
    HorseDTO toDto(Horse entity);
    @Mapping(source = "stableId", target = "stable.id")
    Horse toEntity(HorseDTO dto);
}
