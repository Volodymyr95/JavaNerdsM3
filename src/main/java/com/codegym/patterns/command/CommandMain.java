package com.codegym.patterns.command;

public class CommandMain {
  public static void main(String[] args) {
    Invoker invoker = new Invoker();

    invoker.run(new SaveCommand(new Document()));
  }
}
