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

  @Column(name = "amount", nullable = false)
  private Integer amount;

  @Column(name = "price", nullable = false)
  private Integer price;

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public Integer getAmount() {
    return amount;
  }

  public void setAmount(Integer amount) {
    this.amount = amount;
  }

  public Integer getPrice() {
    return price;
  }

  public void setPrice(Integer price) {
    this.price = price;
  }

  @Override
  public int compareTo(ServiceAmountPrice o) {
    return amount.compareTo(o.amount);
  }
}
