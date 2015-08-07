package ru.iozee;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TestMe {

  private int y;
  private int finalY;

  private static TestMe testMe;

  public TestMe() {
    y = 50;
    finalY = 50;
  }

  static void write() {
    testMe = new TestMe();
  }

  static void read() {
    if (testMe != null) {
      if (testMe.y != 50) {
        System.out.println("y = " + testMe.y);
        System.exit(0);
      }
      if (testMe.finalY != 50) {
        System.out.println("finalY = " + testMe.y);
        System.exit(0);
      }
    }
  }

  public static void main(String[] args) throws Exception {
    ExecutorService executor = Executors.newCachedThreadPool();
    executor.submit(new Runnable() {
      @Override
      public void run() {
        while (true) write();
      }
    });
    executor.submit(new Runnable() {
      @Override
      public void run() {
        while (true) read();
      }
    });
  }

}
