package com.aa.payments.model;

public class Dog extends Animal {
    public Dog() {
        super();
        setType("Dog");
    }

    public Dog(String name, int age) {
        super(name, age, "Dog");
    }
}
