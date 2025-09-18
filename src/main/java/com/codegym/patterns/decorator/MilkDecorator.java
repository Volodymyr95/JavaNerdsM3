package com.codegym.patterns.decorator;

public class MilkDecorator extends CoffeeDecorator {
  public MilkDecorator(Coffee coffee) {
    super(coffee);
  }

  @Override
  public double getPrice() {
    return super.getPrice() + 3;
  }

  @Override
  public String getCoffeeName() {
    return super.getCoffeeName() + ", Milk";
  }
}
