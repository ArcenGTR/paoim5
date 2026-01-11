package com.arcengtr.paoim5.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Stable implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String stableName;

    @OneToMany(mappedBy = "stable", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    @Builder.Default
    private List<Horse> horseList = new ArrayList<>();

    private int maxCapacity;

    public void addHorse(Horse horse) {
        if (horseList.size() < maxCapacity) {
            horseList.add(horse);
            horse.setStable(this);
        } else {
            System.err.println("Stable is full!");
        }
    }

    public int getCurrentSize() {
        return horseList != null ? horseList.size() : 0;
    }


    @Override
    public String toString() {
        return stableName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Stable)) return false;
        Stable stable = (Stable) o;
        return id != null && id.equals(stable.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}