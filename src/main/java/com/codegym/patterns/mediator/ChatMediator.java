package com.codegym.patterns.mediator;

public interface ChatMediator {
  void sendMessage(String message);
  void register(User user);

}
