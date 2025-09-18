package com.codegym.patterns.state;

import com.codegym.patterns.state.StateMain.NewOrderState;
import com.codegym.patterns.state.StateMain.OrderState;

public class StateMain {
  interface OrderState {
    void next(Order order);

    void previous(Order order);

    String getState();

  }

  static class NewOrderState implements OrderState {
    @Override
    public void next(Order order) {
      order.setState(new PaidState());
    }

    @Override
    public void previous(Order order) {
      System.out.println("Already a new order");
    }

    @Override
    public String getState() {
      return "NEW";
    }
  }

  static class PaidState implements OrderState {
    @Override
    public void next(Order order) {
      System.out.println("Order has been paid");
    }

    @Override
    public void previous(Order order) {
      order.setState(new NewOrderState());
    }

    @Override
    public String getState() {
      return "PAID";
    }
  }

  static class Order {
    private OrderState state = new NewOrderState();

    void setState(OrderState state) {
      this.state = state;
    }

    void next() {
      state.next(this);
    }

    void previous() {
      state.previous(this);
    }

    public String getState() {
      return state.getState();
    }
  }

  public static void main(String[] args) {
    Order order = new Order();
    order.next();
    System.out.println(order.getState());
    order.next();
    System.out.println(order.getState());
    order.previous();
    System.out.println(order.getState());
  }
}
