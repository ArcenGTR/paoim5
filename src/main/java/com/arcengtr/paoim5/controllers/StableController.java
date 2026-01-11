package com.arcengtr.paoim5.controllers;

import com.arcengtr.paoim5.dtos.HorseDTO;
import com.arcengtr.paoim5.dtos.StableDTO;
import com.arcengtr.paoim5.mappers.HorseMapper;
import com.arcengtr.paoim5.mappers.StableMapper;
import com.arcengtr.paoim5.models.Stable;
import com.arcengtr.paoim5.repositories.HorseRepository;
import com.arcengtr.paoim5.repositories.StableRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/stable")
@RequiredArgsConstructor
public class StableController {

    private final StableRepository stableRepository;
    private final HorseRepository horseRepository;
    private final StableMapper stableMapper;
    private final HorseMapper horseMapper;

    @GetMapping
    public ResponseEntity<List<StableDTO>> getStable() {
        List<StableDTO> stableDTOS = stableRepository.findAll().stream()
                .map(stableMapper::toDto)
                .toList();

        return ResponseEntity.ok(stableDTOS);
    }

    @GetMapping("{id}")
    public ResponseEntity<List<HorseDTO>> getHorse(@PathVariable Long id) {
        List<HorseDTO> horseDTOS = horseRepository.findAllByStable_Id(id).stream()
                .map(horseMapper::toDto)
                .toList();

        return ResponseEntity.ok(horseDTOS);
    }

    @GetMapping("{id}/csv")
    public ResponseEntity<String> getHorseCsv(@PathVariable Long id) {
        String horseDTOSCsv = horseRepository.findAllByStable_Id(id).stream()
                .map(horseMapper::toDto)
                .map(h -> new StringJoiner(",")
                        .add(String.valueOf(h.getId()))
                        .add(h.getName())
                        .add(h.getBreed())
                        .add(h.getType().name())
                        .add(h.getStatus().name())
                        .add(String.valueOf(h.getAge()))
                        .add(String.valueOf(h.getStableId()))
                        .toString()
                )
                .collect(Collectors.joining("\n"));

        String header = "id,name,breed,type,status,age,stableId\n";

        return ResponseEntity.ok(header + horseDTOSCsv);
    }

    @PostMapping
    public ResponseEntity<StableDTO> addStable(@RequestBody StableDTO stableDTO) {

        Stable stable = stableMapper.toEntity(stableDTO);
        Stable savedStable = stableRepository.save(stable);

        return ResponseEntity.ok(stableMapper.toDto(savedStable));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<StableDTO> deleteStable(@PathVariable Long id) {
        Stable stable = stableRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        stableRepository.delete(stable);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("{id}/fill")
    public ResponseEntity<?> getFillStable(@PathVariable Long id) {
        Stable stable = stableRepository.findById(id)
                .orElseThrow(EntityNotFoundException::new);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("id", id);
        response.put("name", stable.getStableName());
        response.put("fill", stable.getCurrentSize() + "/" + stable.getMaxCapacity());

        return ResponseEntity.ok(response);
    }

}
