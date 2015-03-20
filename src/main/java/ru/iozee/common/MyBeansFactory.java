package ru.iozee.common;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.PostConstruct;

public class MyBeansFactory {

  @Autowired
  // todo @Lazy
  private OrderService orderService;

  @PostConstruct
  public void test() {
    int x = 0;
  }

}
