package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "order")
@Access(AccessType.FIELD)
public class Order extends CommonEntity {
  @ManyToOne
  @JoinColumn(name = "clientId")
  private Client client;

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "order")
  private Set<OrderItem> orderItems;

  public Client getClient() {
    return client;
  }

  public void setClient(Client client) {
    this.client = client;
  }

  public Set<OrderItem> getOrderItems() {
    return orderItems;
  }

  public void setOrderItems(Set<OrderItem> orderItems) {
    this.orderItems = orderItems;
  }
}
