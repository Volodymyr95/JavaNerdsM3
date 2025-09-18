package com.codegym.patterns.decorator;

public class DecoratorMain {
  public static void main(String[] args) {
    Coffee coffee = new SimpleCoffee();
    System.out.println(coffee.getCoffeeName() + " -> " + coffee.getPrice());

    coffee = new MilkDecorator(coffee);
    System.out.println(coffee.getCoffeeName() + " -> " + coffee.getPrice());

    coffee = new SugarDecorator(coffee);
    System.out.println(coffee.getCoffeeName() + " -> " + coffee.getPrice());
  }
}
