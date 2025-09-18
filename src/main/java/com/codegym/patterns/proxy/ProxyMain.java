package com.codegym.patterns.proxy;

public class ProxyMain {
  public static void main(String[] args) {
    Image image = new ProxyImage("test.png");
    image.display();
    image.display();
  }
}
