package com.codegym.patterns.iterator;

import java.util.Iterator;

public class MyCustomCollection implements Iterable<String> {
  private final String[] values;

  public MyCustomCollection(String[] values) {
    this.values = values;
  }

  @Override
  public Iterator<String> iterator() {
    return new MyIterator();
  }

  private class MyIterator implements Iterator<String> {
    int index = 0;
    @Override
    public boolean hasNext() {
      return index < values.length;
    }

    @Override
    public String next() {
      return values[index++];
    }
  }
}
