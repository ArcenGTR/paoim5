package com.arcengtr.paoim5.controllers;

import com.arcengtr.paoim5.dtos.HorseDTO;
import com.arcengtr.paoim5.dtos.RatingDTO;
import com.arcengtr.paoim5.dtos.StableDTO;
import com.arcengtr.paoim5.exceptions.StableCapacityExceededException;
import com.arcengtr.paoim5.mappers.HorseMapper;
import com.arcengtr.paoim5.mappers.RatingMapper;
import com.arcengtr.paoim5.mappers.StableMapper;
import com.arcengtr.paoim5.models.Horse;
import com.arcengtr.paoim5.models.Rating;
import com.arcengtr.paoim5.models.Stable;
import com.arcengtr.paoim5.repositories.HorseRepository;
import com.arcengtr.paoim5.repositories.RatingRepository;
import com.arcengtr.paoim5.repositories.StableRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/horse")
@RequiredArgsConstructor
public class HorseController {

    private final HorseRepository horseRepository;
    private final HorseMapper horseMapper;
    private final RatingRepository ratingRepository;
    private final RatingMapper ratingMapper;
    private final StableRepository stableRepository;
    private final StableMapper stableMapper;

    @PostMapping
    @Transactional
    public ResponseEntity<HorseDTO> addHorse(@RequestBody @Valid HorseDTO horseDTO){

        Stable stable = stableRepository.findById(horseDTO.getStableId())
                .orElseThrow(EntityNotFoundException::new);
        StableDTO stableDTO = stableMapper.toDto(stable);

        if (stable.getHorseList().size() >= stable.getMaxCapacity()) {
            throw new StableCapacityExceededException("Stable Capacity of " + stableDTO.getMaxCapacity() + " exceeded");
        }

        Horse horse = horseMapper.toEntity(horseDTO);
        horse.setStable(stable);
        Horse savedHorse = horseRepository.save(horse);

        return ResponseEntity.status(HttpStatus.CREATED).body(horseMapper.toDto(savedHorse));
    }

    @DeleteMapping("{id}")
    @Transactional
    public ResponseEntity<Void> deleteHorse(@PathVariable Long id){
        Horse horse = horseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Horse not found"));

        horseRepository.delete(horse);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/rating/{id}")
    public ResponseEntity<?> getAvgRating(@PathVariable Long id) {
        Horse horse = horseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Horse not found"));

        double average = horse.getRatings().stream()
                .mapToInt(Rating::getValue)
                .average()
                .orElse(0.0);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", id);
        response.put("name", horse.getName());
        response.put("averageRating", average);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/rating")
    @Transactional
    public ResponseEntity<RatingDTO> addRating(@RequestBody @Valid RatingDTO ratingDTO){

        Rating rating = ratingMapper.toEntity(ratingDTO);
        Rating savedRating = ratingRepository.save(rating);

        return ResponseEntity.status(HttpStatus.CREATED).body(ratingMapper.toDto(savedRating));
    }
}
