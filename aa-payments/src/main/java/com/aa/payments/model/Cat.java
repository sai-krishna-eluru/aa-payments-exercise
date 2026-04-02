package com.aa.payments.model;

public class Cat extends Animal {
    public Cat() {
        super();
        setType("Cat");
    }

    public Cat(String name, int age) {
        super(name, age, "Cat");
    }
}
