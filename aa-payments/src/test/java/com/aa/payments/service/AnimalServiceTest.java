package com.aa.payments.service;

import com.aa.payments.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnimalServiceTest {

    private AnimalService animalService;

    @BeforeEach
    void setUp() {
        animalService = new AnimalService();
    }


    @Test
    @DisplayName("getAnimals() returns a non-empty list")
    void getAnimals_returnsNonEmptyList() {
        List<Animal> animals = animalService.getAnimals();
        assertNotNull(animals);
        assertFalse(animals.isEmpty());
    }

    @Test
    @DisplayName("getAnimals() contains mixed types")
    void getAnimals_containsMixedTypes() {
        List<Animal> animals = animalService.getAnimals();
        boolean hasDog  = animals.stream().anyMatch(a -> a instanceof Dog);
        boolean hasCat  = animals.stream().anyMatch(a -> a instanceof Cat);
        boolean hasBird = animals.stream().anyMatch(a -> a instanceof Bird);
        boolean hasFish = animals.stream().anyMatch(a -> a instanceof Fish);
        assertTrue(hasDog && hasCat && hasBird && hasFish,
                "getAnimals should contain Dogs, Cats, Birds and Fish");
    }

    @Test
    @DisplayName("Every animal has a non-null name and positive age")
    void getAnimals_allFieldsValid() {
        animalService.getAnimals().forEach(a -> {
            assertNotNull(a.getName(), "name should not be null");
            assertNotNull(a.getType(), "type should not be null");
            assertTrue(a.getAge() >= 0, "age should be non-negative");
        });
    }


    @Test
    @DisplayName("getDogs() returns only Dog instances")
    void getDogs_returnsOnlyDogs() {
        List<Dog> dogs = animalService.getDogs();
        assertNotNull(dogs);
        assertFalse(dogs.isEmpty());
        dogs.forEach(d -> {
            assertInstanceOf(Dog.class, d);
            assertEquals("Dog", d.getType());
        });
    }

    @Test
    @DisplayName("getDogs() returns at least one dog")
    void getDogs_hasAtLeastOneDog() {
        assertTrue(animalService.getDogs().size() >= 1);
    }


    @Test
    @DisplayName("getCats() returns only Cat instances")
    void getCats_returnsOnlyCats() {
        List<Cat> cats = animalService.getCats();
        assertNotNull(cats);
        assertFalse(cats.isEmpty());
        cats.forEach(c -> {
            assertInstanceOf(Cat.class, c);
            assertEquals("Cat", c.getType());
        });
    }

    @Test
    @DisplayName("getBirds() returns only Bird instances")
    void getBirds_returnsOnlyBirds() {
        List<Bird> birds = animalService.getBirds();
        assertNotNull(birds);
        assertFalse(birds.isEmpty());
        birds.forEach(b -> {
            assertInstanceOf(Bird.class, b);
            assertEquals("Bird", b.getType());
        });
    }

    @Test
    @DisplayName("getFishes() returns only Fish instances")
    void getFishes_returnsOnlyFish() {
        List<Fish> fishes = animalService.getFishes();
        assertNotNull(fishes);
        assertFalse(fishes.isEmpty());
        fishes.forEach(f -> {
            assertInstanceOf(Fish.class, f);
            assertEquals("Fish", f.getType());
        });
    }


    @Test
    @DisplayName("Dog, Cat, Bird, Fish all extend Animal")
    void subclasses_extendAnimal() {
        assertInstanceOf(Animal.class, new Dog("Rex", 3));
        assertInstanceOf(Animal.class, new Cat("Mittens", 2));
        assertInstanceOf(Animal.class, new Bird("Tweety", 1));
        assertInstanceOf(Animal.class, new Fish("Nemo", 1));
    }
}
