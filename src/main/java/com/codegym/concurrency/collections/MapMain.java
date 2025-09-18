package com.codegym.concurrency.collections;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

public class MapMain {
  public static void main(String[] args) {

    ConcurrentHashMap<String, Integer> map = new ConcurrentHashMap<>();
    map.putIfAbsent("a", 1);
    map.putIfAbsent("b", 2);

    map.computeIfPresent("a", (k, v) -> v + 5);
    System.out.println(map);

    CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

    ConcurrentLinkedQueue<Integer> queue = new ConcurrentLinkedQueue<>();
    queue.add(1);
    queue.add(2);




  }
}
