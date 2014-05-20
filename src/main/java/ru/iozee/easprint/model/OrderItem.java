package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 16.05.2014
 */
@Entity
@Table(name = "order_item")
public class OrderItem extends CommonEntity {
  @ManyToOne
  @JoinColumn(name = "orderId")
  private Order order;

  @ManyToOne
  @JoinColumn(name = "serviceId")
  private Service service;

  public Order getOrder() {
    return order;
  }

  public void setOrder(Order order) {
    this.order = order;
  }

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }
}
