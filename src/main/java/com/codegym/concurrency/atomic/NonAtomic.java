package com.codegym.concurrency.atomic;

public class NonAtomic {
  private static volatile int counter = 0;

  public static void main(String[] args) throws InterruptedException {
    Runnable runnable = () -> {
      for (int i = 0; i < 10000; i++) {
        counter++;
      }
    };

    Thread thread = new Thread(runnable);
    Thread thread2 = new Thread(runnable);

    thread.start();
    thread2.start();
    thread.join();
    thread2.join();

    System.out.println(counter);
  }
}
