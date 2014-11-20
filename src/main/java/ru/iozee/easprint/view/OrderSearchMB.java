package ru.iozee.easprint.view;

import org.springframework.stereotype.Component;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

/**
 * @author izerenev
 *         Date: 20.11.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderSearchMB {

  @Resource
  private OrderService orderService;

  private String orderId;

  private Client client;

  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  public Client getClient() {
    return client;
  }

  public void setClient(Client client) {
    this.client = client;
  }

  public void search() {

  }
}
