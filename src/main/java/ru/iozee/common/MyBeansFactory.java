package ru.iozee.common;

import com.mysema.query.jpa.JPQLQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import ru.iozee.easprint.dao.OrderDao;
import ru.iozee.easprint.service.ClientService;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.ServiceService;

public class MyBeansFactory {

  private MyBeansFactory() {
  }

  public static MyBeansFactory getInstance() {
    return (MyBeansFactory) IozeeApplication.getApplicationContext().getBean("myBeansFactory");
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

  @Autowired
  @Lazy
  private OrderDao orderDao;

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

  public JPQLQuery getJpqlQuery() {
    return orderDao.getJpqlQuery();
  }

}
