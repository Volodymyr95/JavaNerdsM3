package com.codegym.patterns.visitor;

public interface ShapeVisitor {
  void visit(Circle visitor);
  void visit(Rectangle visitor);
}
