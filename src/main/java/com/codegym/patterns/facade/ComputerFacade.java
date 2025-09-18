package com.codegym.patterns.facade;

public class ComputerFacade {
  private Memory memory;
  private CPU cpu;
  private HardDrive hardDrive;

  public ComputerFacade() {
    this.memory = new  Memory();
    this.cpu = new CPU();
    this.hardDrive = new  HardDrive();
  }

  public void start() {
    System.out.println("Computer start");
    cpu.start();
    memory.load();
    hardDrive.read();
    System.out.println("Init done");
  }
}
