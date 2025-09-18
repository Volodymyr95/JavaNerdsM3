package com.codegym.concurrency.executors;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExecutorsMain {
  public static void main(String[] args) {
    ExecutorService executorService = Executors.newFixedThreadPool(2);

    for (int i = 0; i <= 5; i++) {
      int taskId = i;
      executorService.submit(
          () -> {
            System.out.println("Task " + taskId + " is running by " + Thread.currentThread().getName());
          }
      );
    }
    executorService.shutdown();
  }
}
