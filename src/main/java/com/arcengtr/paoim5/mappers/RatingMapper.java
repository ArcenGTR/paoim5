package com.arcengtr.paoim5.mappers;

import com.arcengtr.paoim5.dtos.RatingDTO;
import com.arcengtr.paoim5.models.Rating;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.WARN
)
public interface RatingMapper {
    @Mapping(source = "horseId", target = "horse.id")
    Rating toEntity(RatingDTO dto);
    @Mapping(source = "horse.id", target = "horseId")
    RatingDTO toDto(Rating entity);
}
