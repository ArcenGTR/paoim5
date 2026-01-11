package com.arcengtr.paoim5.controllers;

import com.arcengtr.paoim5.models.Horse;
import com.arcengtr.paoim5.models.Stable;
import com.arcengtr.paoim5.repositories.HorseRepository;
import com.arcengtr.paoim5.repositories.StableRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc
public class StableControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private StableRepository stableRepository;

    @MockitoBean
    private HorseRepository horseRepository;

    @Test
    void shouldReturnStableFillStatus() throws Exception {
        Stable stable = Stable.builder()
                .id(1L)
                .stableName("Main Barn")
                .maxCapacity(10)
                .horseList(List.of(new Horse(), new Horse()))
                .build();

        when(stableRepository.findById(1L)).thenReturn(Optional.of(stable));

        mockMvc.perform(get("/api/stable/1/fill"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fill").value("2/10"))
                .andExpect(jsonPath("$.name").value("Main Barn"));
    }

    @Test
    void shouldReturnNotFoundForInvalidStable() throws Exception {
        when(stableRepository.findById(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/stable/99/fill"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Not Found"));
    }
}