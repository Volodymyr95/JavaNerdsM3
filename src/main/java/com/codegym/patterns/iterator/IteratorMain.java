package com.codegym.patterns.iterator;

public class IteratorMain {
  public static void main(String[] args) {
    String[] values = new String[] {"1", "2", "3", "4", "5", "6", "7", "8"};

    for (String s : new MyCustomCollection(values)) {
      System.out.println(s);
    }
  }
}
