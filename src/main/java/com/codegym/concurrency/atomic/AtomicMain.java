package com.codegym.concurrency.atomic;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicMain {
  private static AtomicInteger counter = new AtomicInteger(0);

  public static void main(String[] args) throws InterruptedException {
    Runnable runnable = () -> {
      for (int i = 0; i < 10000; i++) {
        counter.incrementAndGet();
      }
    };

    Thread thread = new Thread(runnable);
    Thread thread2 = new Thread(runnable);
    thread2.start();
    thread.start();

    thread.join();
    thread2.join();

    System.out.println(counter);
  }
}
