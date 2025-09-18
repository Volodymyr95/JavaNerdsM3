package com.codegym.patterns.visitor;

public class AreaCalculator implements ShapeVisitor {
  @Override
  public void visit(Circle visitor) {
    double area = visitor.radius * visitor.radius;
    System.out.println("Area: " + area);
  }

  @Override
  public void visit(Rectangle visitor) {
    double area = visitor.h * visitor.w;
    System.out.println("Area: " + area);
  }
}
