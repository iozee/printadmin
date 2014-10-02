package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 29.09.2014
 */
@Entity
@Table(name = "order_page_count")
@Access(AccessType.FIELD)
public class OrderPageCount extends CommonEntity {

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "orderItem")
  private OrderItem orderItem;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "service")
  private Service service;

  @Column(name = "pageCount", nullable = false)
  private Integer pageCount;

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public Integer getPageCount() {
    return pageCount;
  }

  public void setPageCount(Integer pageCount) {
    this.pageCount = pageCount;
  }
}