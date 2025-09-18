package com.codegym.patterns.decorator;

public class SimpleCoffee implements Coffee {
  @Override
    public String getCoffeeName() {
    return "Coffee";
  }
  @Override
  public double getPrice() {
    return 7.0;
  }
}
