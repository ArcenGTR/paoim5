package com.arcengtr.paoim5.models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Rating {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "rating_value", nullable = false)
    private int value;

    @Column(nullable = false)
    private String description;

    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "horse_id", nullable = false)
    private Horse horse;
}