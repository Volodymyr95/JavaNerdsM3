package com.codegym.patterns.observer;

import java.util.ArrayList;
import java.util.List;

public class PricePublisher {
  private final List<Listener> listeners = new ArrayList<>();

  public void subscribe(Listener listener) {
    listeners.add(listener);
  }

  public void change(double price) {
    for (Listener listener : listeners) {
      listener.onPriceChanged(price);
    }
  }
}
