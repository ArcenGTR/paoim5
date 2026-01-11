package com.arcengtr.paoim5.repositories;

import com.arcengtr.paoim5.dtos.HorseDTO;
import com.arcengtr.paoim5.models.Horse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HorseRepository extends JpaRepository<Horse, Long> {

    List<Horse> findAllByStable_Id(Long stableId);
}
