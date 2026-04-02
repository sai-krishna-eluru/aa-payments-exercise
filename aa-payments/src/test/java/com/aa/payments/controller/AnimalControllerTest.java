package com.aa.payments.controller;

import com.aa.payments.model.*;
import com.aa.payments.service.AnimalService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AnimalController.class)
class AnimalControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AnimalService animalService;

    @Test
    @DisplayName("GET /animals returns 200 with list of animals")
    void getAnimals_returns200WithList() throws Exception {
        when(animalService.getAnimals()).thenReturn(List.of(
                new Dog("Rex", 3),
                new Cat("Whiskers", 5),
                new Bird("Tweety", 2),
                new Fish("Nemo", 1)
        ));

        mockMvc.perform(get("/animals").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(4))
                .andExpect(jsonPath("$[0].name").value("Rex"))
                .andExpect(jsonPath("$[0].type").value("Dog"));
    }

    @Test
    @DisplayName("GET /animals returns empty list when no animals exist")
    void getAnimals_returnsEmptyList() throws Exception {
        when(animalService.getAnimals()).thenReturn(List.of());

        mockMvc.perform(get("/animals").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @DisplayName("GET /dogs returns 200 with list of dogs")
    void getDogs_returns200WithDogs() throws Exception {
        when(animalService.getDogs()).thenReturn(List.of(
                new Dog("Rex", 3),
                new Dog("Buddy", 4)
        ));

        mockMvc.perform(get("/dogs").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Rex"))
                .andExpect(jsonPath("$[0].type").value("Dog"))
                .andExpect(jsonPath("$[1].name").value("Buddy"));
    }

    @Test
    @DisplayName("GET /dogs all items have type 'Dog'")
    void getDogs_allItemsAreDogs() throws Exception {
        when(animalService.getDogs()).thenReturn(List.of(
                new Dog("Max", 2), new Dog("Charlie", 7)
        ));

        mockMvc.perform(get("/dogs").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].type").value("Dog"))
                .andExpect(jsonPath("$[1].type").value("Dog"));
    }


    @Test
    @DisplayName("GET /cats returns 200 with list of cats")
    void getCats_returns200WithCats() throws Exception {
        when(animalService.getCats()).thenReturn(List.of(
                new Cat("Luna", 6), new Cat("Mittens", 3)
        ));

        mockMvc.perform(get("/cats").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].type").value("Cat"));
    }

    @Test
    @DisplayName("GET /birds returns 200 with list of birds")
    void getBirds_returns200WithBirds() throws Exception {
        when(animalService.getBirds()).thenReturn(List.of(
                new Bird("Tweety", 2), new Bird("Polly", 4)
        ));

        mockMvc.perform(get("/birds").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].type").value("Bird"));
    }

    @Test
    @DisplayName("GET /fishes returns 200 with list of fish")
    void getFishes_returns200WithFish() throws Exception {
        when(animalService.getFishes()).thenReturn(List.of(
                new Fish("Nemo", 1), new Fish("Dory", 2)
        ));

        mockMvc.perform(get("/fishes").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].type").value("Fish"))
                .andExpect(jsonPath("$[0].name").value("Nemo"));
    }


    @Test
    @DisplayName("Animal response objects contain name, age and type fields")
    void animal_responseContainsAllFields() throws Exception {
        when(animalService.getDogs()).thenReturn(List.of(new Dog("Rex", 3)));

        mockMvc.perform(get("/dogs").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rex"))
                .andExpect(jsonPath("$[0].age").value(3))
                .andExpect(jsonPath("$[0].type").value("Dog"));
    }


    @Test
    @DisplayName("GET /unknown returns 404")
    void unknownEndpoint_returns404() throws Exception {
        mockMvc.perform(get("/unknown").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
