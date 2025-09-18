package com.codegym.patterns.bridge;

public class BridgeMain {
  public static void main(String[] args) {
    Circle circle = new Circle(new RedColor());
    Squre squre = new Squre(new BlueColor());
  }
}
