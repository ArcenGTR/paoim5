package com.arcengtr.paoim5.controllers;

import com.arcengtr.paoim5.dtos.HorseDTO;
import com.arcengtr.paoim5.enums.HorseCondition;
import com.arcengtr.paoim5.enums.HorseType;
import com.arcengtr.paoim5.models.Horse;
import com.arcengtr.paoim5.models.Rating;
import com.arcengtr.paoim5.models.Stable;
import com.arcengtr.paoim5.repositories.HorseRepository;
import com.arcengtr.paoim5.repositories.RatingRepository;
import com.arcengtr.paoim5.repositories.StableRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class HorseControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private HorseRepository horseRepository;

    @MockitoBean
    private StableRepository stableRepository;

    @MockitoBean
    private RatingRepository ratingRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldAddHorseSuccessfully() throws Exception {
        Stable stable = Stable.builder().id(1L).maxCapacity(5).horseList(new ArrayList<>()).build();
        HorseDTO horseDTO = HorseDTO.builder()
                .name("Spirit")
                .breed("Mustang")
                .type(HorseType.GORACOKRWISTY)
                .status(HorseCondition.ZDROWY)
                .age(5)
                .stableId(1L)
                .build();

        when(stableRepository.findById(1L)).thenReturn(Optional.of(stable));
        when(horseRepository.save(any(Horse.class))).thenAnswer(i -> i.getArguments()[0]);

        mockMvc.perform(post("/api/horse")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(horseDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Spirit"));
    }

    @Test
    void shouldReturnConflictWhenStableIsFull() throws Exception {
        List<Horse> fullList = new ArrayList<>();
        for(int i=0; i<2; i++) fullList.add(new Horse());
        Stable stable = Stable.builder().id(1L).maxCapacity(2).horseList(fullList).build();

        HorseDTO horseDTO = HorseDTO.builder().name("Failed").stableId(1L).age(3).build();

        when(stableRepository.findById(1L)).thenReturn(Optional.of(stable));

        mockMvc.perform(post("/api/horse")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(horseDTO)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.error").value("Stable Capacity Exceeded"));
    }

    @Test
    void shouldGetAverageRating() throws Exception {
        Horse horse = Horse.builder()
                .id(1L)
                .name("Thunder")
                .ratings(List.of(
                        Rating.builder().value(5).build(),
                        Rating.builder().value(3).build()
                ))
                .build();

        when(horseRepository.findById(1L)).thenReturn(Optional.of(horse));

        mockMvc.perform(get("/api/horse/rating/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.averageRating").value(4.0))
                .andExpect(jsonPath("$.name").value("Thunder"));
    }
}