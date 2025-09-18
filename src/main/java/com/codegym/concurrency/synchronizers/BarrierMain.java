package com.codegym.concurrency.synchronizers;

import java.util.concurrent.CyclicBarrier;

public class BarrierMain {
  public static void main(String[] args) {
    CyclicBarrier cyclicBarrier = new CyclicBarrier(3,
        () -> System.out.println("Barrier is started"));

    Runnable runnable = () -> {
      System.out.println("Barrier prepared " + Thread.currentThread().getName());
      try {
        cyclicBarrier.await();
      } catch (Exception e) {
      }
      System.out.println("Barrier is starting " + Thread.currentThread().getName());
    };

    new Thread(runnable).start();
    new Thread(runnable).start();
    new Thread(runnable).start();
  }
}
