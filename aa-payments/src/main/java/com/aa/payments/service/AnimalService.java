package com.aa.payments.service;

import com.aa.payments.model.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnimalService {

    public List<Animal> getAnimals() {
        return List.of(
                new Dog("Rex", 3),
                new Cat("Whiskers", 5),
                new Bird("Tweety", 2),
                new Fish("Nemo", 1),
                new Dog("Buddy", 4),
                new Cat("Luna", 6)
        );
    }

    public List<Dog> getDogs() {
        return List.of(
                new Dog("Rex", 3),
                new Dog("Buddy", 4),
                new Dog("Max", 2),
                new Dog("Charlie", 7)
        );
    }

    public List<Cat> getCats() {
        return List.of(
                new Cat("Whiskers", 5),
                new Cat("Luna", 6),
                new Cat("Mittens", 3),
                new Cat("Shadow", 8)
        );
    }

    public List<Bird> getBirds() {
        return List.of(
                new Bird("Tweety", 2),
                new Bird("Polly", 4),
                new Bird("Sky", 1),
                new Bird("Rio", 3)
        );
    }

    public List<Fish> getFishes() {
        return List.of(
                new Fish("Nemo", 1),
                new Fish("Dory", 2),
                new Fish("Goldie", 3),
                new Fish("Bubbles", 1)
        );
    }
}
