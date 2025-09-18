package com.codegym.patterns.mediator;

public class User {
  private String name;
  private ChatMediator chatMediator;

  public User(String name, ChatMediator chatMediator) {
    this.name = name;
    this.chatMediator = chatMediator;
  }

  public void sendMessage(String message) {
    System.out.println(message + " sent from " + this.name);
    chatMediator.sendMessage(message);
  }

  public void receive(String msg) {
    System.out.println("MSG received: " + msg);
  }

}
