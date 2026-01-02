package com.sachin.patterns.Decorator;

public class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription()+", Milk";
    }
    public int cost() {
        return coffee.cost()+10;
    }
}
