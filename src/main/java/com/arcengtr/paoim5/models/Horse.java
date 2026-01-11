package com.arcengtr.paoim5.models;

import com.arcengtr.paoim5.enums.HorseCondition;
import com.arcengtr.paoim5.enums.HorseType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Horse implements Comparable<Horse> {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String breed;

    @Enumerated(EnumType.STRING)
    private HorseType type;

    @Enumerated(EnumType.STRING)
    private HorseCondition status;

    private int age;
    private double price;
    private double weight;
    private LocalDate lastCheckupDate;

    @ManyToOne
    @JoinColumn(name = "stable_id")
    private Stable stable;

    @OneToMany(mappedBy = "horse", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @Builder.Default
    private List<Rating> ratings = new ArrayList<>();

    @Override
    public int compareTo(Horse other) {
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return name;
    }
}