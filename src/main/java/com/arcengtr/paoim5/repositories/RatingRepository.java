package com.arcengtr.paoim5.repositories;

import com.arcengtr.paoim5.models.Rating;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RatingRepository extends JpaRepository<Rating, Long> {
}
