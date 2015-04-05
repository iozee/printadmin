package ru.iozee.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import ru.iozee.easprint.service.OrderService;

public class MyBeansFactory {

  private MyBeansFactory() {
  }

  public static MyBeansFactory getInstance() {
    return (MyBeansFactory) IozeeApplication.getApplicationContext().getBean("myBeansFactory");
  }

  @Autowired
  @Lazy
  private OrderService orderService;



  public OrderService getOrderService() {
    return orderService;
  }


}
