package com.arcengtr.paoim5.dtos;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RatingDTO {
    private Long id;

    @Min(value = 1, message = "Rating value should be in range 1-5")
    @Max(value = 5, message = "Rating value should be in range 1-5")
    private int value;

    private String description;

    @Past(message = "Date should be in the past")
    private LocalDate date;

    private Long horseId;

}
