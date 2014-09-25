package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 25.09.2014
 */
@Entity
@Table(name = "order_format")
@Access(AccessType.FIELD)
public class OrderFormat extends CommonEntity {

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "orderItem")
  private OrderItem orderItem;

  @Column(name = "width")
  private int width;

  @Column(name = "height")
  private int height;

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public int getWidth() {
    return width;
  }

  public void setWidth(int width) {
    this.width = width;
  }

  public int getHeight() {
    return height;
  }

  public void setHeight(int height) {
    this.height = height;
  }
}