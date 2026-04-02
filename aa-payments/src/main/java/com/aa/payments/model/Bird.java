package com.aa.payments.model;

public class Bird extends Animal {
    public Bird() {
        super();
        setType("Bird");
    }

    public Bird(String name, int age) {
        super(name, age, "Bird");
    }
}
