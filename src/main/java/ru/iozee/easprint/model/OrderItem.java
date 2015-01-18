package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * @author izerenev
 *         Date: 16.05.2014
 */
@Entity
@Table(name = "order_item")
@Access(AccessType.FIELD)
@Inheritance(strategy = InheritanceType.JOINED)
public class OrderItem extends CommonEntity {

  @ManyToOne
  @JoinColumn(name = "orderId", nullable = false)
  private Order order;

  @ManyToOne
  @JoinColumn(name = "serviceId", nullable = false)
  private Service service;

  @ManyToOne
  @JoinColumn(name = "status", nullable = false)
  private OrderItemStatus status;

  @Column(name = "amount", nullable = false)
  private int amount;

  @Column(name = "cost")
  private BigDecimal cost;

  @Column(name = "comment")
  private String comment;

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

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

  public OrderItemStatus getStatus() {
    return status;
  }

  public void setStatus(OrderItemStatus status) {
    this.status = status;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public void setCost(BigDecimal cost) {
    this.cost = cost;
  }

  public String getComment() {
    return comment;
  }

  public void setComment(String comment) {
    this.comment = comment;
  }
}
