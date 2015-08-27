package ru.iozee.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import ru.iozee.easprint.service.ClientService;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.ServiceService;

/**
 * Needed for @Autowired injections to work with WELD
 */
public class MyBeansFactory {

  public MyBeansFactory() {
  }

  public static MyBeansFactory getInstance() {
    return IozeeApplication.getApplicationContext().getBean(MyBeansFactory.class);
  }

  @Autowired
  @Lazy
  private OrderService orderService;

  @Autowired
  @Lazy
  private OrderItemService orderItemService;

  @Autowired
  @Lazy
  private ClientService clientService;

  @Autowired
  @Lazy
  private ServiceService serviceService;

  public OrderService getOrderService() {
    return orderService;
  }

  public OrderItemService getOrderItemService() {
    return orderItemService;
  }

  public ClientService getClientService() {
    return clientService;
  }

  public ServiceService getServiceService() {
    return serviceService;
  }
}
