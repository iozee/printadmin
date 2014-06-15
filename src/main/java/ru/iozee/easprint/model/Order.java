package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;
import java.util.Date;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "\"order\"")
@Access(AccessType.FIELD)
public class Order extends CommonEntity {
  @ManyToOne
  @JoinColumn(name = "clientId", nullable = false)
  private Client client;

  @OneToMany(fetch = FetchType.LAZY, mappedBy = "order")
  private Set<OrderItem> orderItems;

  @Column(name = "itemCount")
  private int itemCount;

  @Column(name = "dateCreated")
  private Date dateCreated;

  @ManyToOne
  @JoinColumn(name = "status", nullable = false)
  private OrderStatus status;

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

  public int getItemCount() {
    return itemCount;
  }

  public void setItemCount(int itemCount) {
    this.itemCount = itemCount;
  }

  public Date getDateCreated() {
    return dateCreated;
  }

  public void setDateCreated(Date dateCreated) {
    this.dateCreated = dateCreated;
  }

  public OrderStatus getStatus() {
    return status;
  }

  public void setStatus(OrderStatus orderStatus) {
    this.status = orderStatus;
  }
}
