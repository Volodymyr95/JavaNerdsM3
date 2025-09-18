package com.codegym.concurrency;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReedWriteLockMain {
  private static ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
  private static Lock readLock = reentrantReadWriteLock.readLock();
  private static Lock writeLock = reentrantReadWriteLock.writeLock();
  private static int data = 0;

  public static void main(String[] args) {
    Runnable readRunnable = () -> {
      readLock.lock();
      try {
        System.out.println("Read: " + data);
      } finally {
        readLock.unlock();
      }
    };

    Runnable write = () -> {
      writeLock.lock();
      try {
        System.out.println("Write: " + ++data);
      } finally {
        writeLock.unlock();
      }
    };

    new Thread(readRunnable).start();
    new Thread(write).start();
  }
}
