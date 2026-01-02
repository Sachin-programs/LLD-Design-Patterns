package com.sachin.patterns.Decorator;

public class Sugar extends CoffeeDecorator {
    public Sugar(Coffee coffee) {
        super(coffee);
    }
    @Override
    public String getDescription() {
        return coffee.getDescription()+", sugar";
    }

    @Override
    public int cost() {
        return coffee.cost()+10;
    }
}
