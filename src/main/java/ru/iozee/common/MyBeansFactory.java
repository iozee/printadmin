package ru.iozee.common;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import ru.iozee.common.criteria.jpqlfactory.IJPQLQueryFactory;
import ru.iozee.easprint.service.ClientService;
import ru.iozee.easprint.service.OrderItemService;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.service.ServiceService;

@Repository
public class MyBeansFactory {

  private MyBeansFactory() {
  }

  public static MyBeansFactory getInstance() {
    return (MyBeansFactory) IozeeApplication.getApplicationContext().getBean("myBeansFactory");
  }

  @Autowired
  private SessionFactory sessionFactory;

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
  private IJPQLQueryFactory jpqlQueryFactory;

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

  public IJPQLQueryFactory getJpqlQueryFactory() {
    return jpqlQueryFactory;
  }

  public SessionFactory getSessionFactory() {
    return sessionFactory;
  }
}
