package com.codegym.patterns.observer;

public class ObserverMain {
  public static void main(String[] args) {
    PricePublisher pricePublisher = new PricePublisher();
    pricePublisher.subscribe(l -> System.out.println("price from publisher: " + l));
    pricePublisher.change(100);
  }
}
