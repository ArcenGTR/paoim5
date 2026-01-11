package com.arcengtr.paoim5.dtos;

import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StableDTO {
    private Long id;
    private String stableName;

    @Positive(message = "Capacity must be positive")
    private int maxCapacity;
}
