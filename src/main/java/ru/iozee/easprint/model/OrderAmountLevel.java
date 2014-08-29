package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Entity
@Table(name = "order_amount_level")
@Access(AccessType.FIELD)
public class OrderAmountLevel extends CommonEntity {

  @ManyToOne
  @JoinColumn(name = "service", nullable = false)
  private Service service;

  @Column(name = "amount", nullable = false)
  private int amount;

  @Column(name = "price", nullable = false)
  private int price;

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public int getPrice() {
    return price;
  }

  public void setPrice(int price) {
    this.price = price;
  }
}
