package ru.iozee.easprint.model;

import org.hibernate.annotations.BatchSize;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.model.comparators.IdComparator;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.*;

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
  @BatchSize(size = 2)
  private Set<OrderItem> orderItems;

  @Column(name = "itemCount")
  private int itemCount;

  @Column(name = "dateCreated")
  private Date dateCreated;

  @Column(name = "timeCreated")
  private Date timeCreated;

  @Column(name = "readiness")
  private byte readiness;

  @ManyToOne
  @JoinColumn(name = "status", nullable = false)
  private OrderStatus status;

  @Column(name = "cost")
  private BigDecimal cost;

  @Column(name = "orderId", nullable = false)
  private String orderId;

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

  public Date getTimeCreated() {
    return timeCreated;
  }

  public void setTimeCreated(Date timeCreated) {
    this.timeCreated = timeCreated;
  }

  public byte getReadiness() {
    return readiness;
  }

  public void setReadiness(byte readiness) {
    this.readiness = readiness;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public void setCost(BigDecimal cost) {
    this.cost = cost;
  }

  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  /**
   * Только для отображения списка позиций по порядку.
   *
   * @return
   */
  public List<OrderItem> getOrderItemList() {
    if (orderItems == null) {
      return null;
    }
    List<OrderItem> list = new ArrayList<OrderItem>(orderItems);
    Collections.sort(list, new IdComparator());
    List<OrderItem> orderItemList = list;
    return orderItemList;
  }
}
