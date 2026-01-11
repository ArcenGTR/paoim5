package com.arcengtr.paoim5.dtos;

import com.arcengtr.paoim5.enums.HorseCondition;
import com.arcengtr.paoim5.enums.HorseType;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HorseDTO {
    private Long id;
    private String name;
    private String breed;
    private HorseType type;
    private HorseCondition status;

    @Positive(message = "Age must be positive")
    private int age;

    @Past(message = "Date should be in the past")
    private LocalDate lastCheckupDate;
    private Long stableId;

}
