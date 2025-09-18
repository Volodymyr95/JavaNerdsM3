package com.codegym.patterns.bridge;

public class Squre extends Shape {

  public Squre(Color color) {
    super(color);
  }

  @Override
  public String draw() {
    return "draw square with color" + color;
  }
}
