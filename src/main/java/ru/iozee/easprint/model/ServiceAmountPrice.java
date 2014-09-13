package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 31.08.2014
 */
@Entity
@Table(name = "service_amount_price")
@Access(AccessType.FIELD)
public class ServiceAmountPrice extends CommonEntity implements Comparable<ServiceAmountPrice> {

  @ManyToOne
  @JoinColumn(name = "service", nullable = false)
  private Service service;

  @Column(name = "amountFrom", nullable = false)
  private int amountFrom;

  @Column(name = "amountTo", nullable = false)
  private int amountTo;

  @Column(name = "price", nullable = false)
  private Integer price;

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public int getAmountFrom() {
    return amountFrom;
  }

  public void setAmountFrom(int amount) {
    this.amountFrom = amount;
  }

  public int getAmountTo() {
    return amountTo;
  }

  public void setAmountTo(int amountTo) {
    this.amountTo = amountTo;
  }

  public Integer getPrice() {
    return price;
  }

  public void setPrice(Integer price) {
    this.price = price;
  }

  @Override
  public int compareTo(ServiceAmountPrice o) {
    if (amountFrom > o.amountFrom) {
      return 1;
    }
    if (amountFrom < o.amountFrom) {
      return -1;
    }
    return 0;
  }
}
