package com.aa.payments.model;

public class Fish extends Animal {
    public Fish() {
        super();
        setType("Fish");
    }

    public Fish(String name, int age) {
        super(name, age, "Fish");
    }
}
