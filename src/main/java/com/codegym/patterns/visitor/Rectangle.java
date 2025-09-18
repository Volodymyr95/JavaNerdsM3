package com.codegym.patterns.visitor;

public class Rectangle implements Shape {
  double w, h;
  public Rectangle(double w, double h) {
    this.w = w;
  }
  @Override
  public void accept(ShapeVisitor visitor) {
    visitor.visit(this);
  }
}
