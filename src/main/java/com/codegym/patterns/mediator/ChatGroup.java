package com.codegym.patterns.mediator;

import java.util.ArrayList;
import java.util.List;

public class ChatGroup implements ChatMediator {
  private final List<User> users = new ArrayList<User>();

  @Override
  public void sendMessage(String message) {
    users.forEach(user -> user.receive(message));
  }

  @Override
  public void register(User user) {
    users.add(user);
  }
}
