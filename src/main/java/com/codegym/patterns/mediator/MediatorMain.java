package com.codegym.patterns.mediator;

public class MediatorMain {
  public static void main(String[] args) {
    ChatGroup chatGroup = new ChatGroup();
    User user1 = new User("user1", chatGroup);
    User user2 = new User("user2", chatGroup);
    User user3 = new User("user3", chatGroup);

    chatGroup.register(user1);
    chatGroup.register(user2);
    chatGroup.register(user3);

    user1.sendMessage("hello");
  }
}
