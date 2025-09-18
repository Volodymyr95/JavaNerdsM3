package com.codegym.patterns.command;

import java.util.ArrayDeque;
import java.util.Deque;

public class Invoker {
  Deque<Command> commands = new ArrayDeque<>();

  public void run(Command command) {
    command.execute();
    commands.push(command);
  }
}
