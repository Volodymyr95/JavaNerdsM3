package com.codegym.patterns.visitor;

import java.util.List;

public class VisitorMain {
  public static void main(String[] args) {
    List<Shape> shapes = List.of(new Circle(3), new Rectangle(4, 4));

    AreaCalculator areaCalculator = new AreaCalculator();
    shapes.forEach(shape -> {shape.accept(areaCalculator);});
  }
}
