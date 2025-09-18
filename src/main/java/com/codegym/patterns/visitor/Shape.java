package com.codegym.patterns.visitor;

public interface Shape {
  void accept(ShapeVisitor visitor);

}
