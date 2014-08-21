package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Entity
@Table(name = "client")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Client extends NamedCommonEntity {

  @Column(name = "phoneFirst")
  private String phoneFirst;

  @Column(name = "phoneSecond")
  private String phoneSecond;

  @Column(name = "mobileFirst")
  private String mobileFirst;

  @Column(name = "mobileSecond")
  private String mobileSecond;

  @Column(name = "email")
  private String email;

  @Column(name = "ordersCount")
  private int ordersCount;

  @Column(name = "discount")
  private int discount;

  public String getPhoneFirst() {
    return phoneFirst;
  }

  public void setPhoneFirst(String phoneFirst) {
    this.phoneFirst = phoneFirst;
  }

  public String getPhoneSecond() {
    return phoneSecond;
  }

  public void setPhoneSecond(String phoneSecond) {
    this.phoneSecond = phoneSecond;
  }

  public String getMobileFirst() {
    return mobileFirst;
  }

  public void setMobileFirst(String mobileFirst) {
    this.mobileFirst = mobileFirst;
  }

  public String getMobileSecond() {
    return mobileSecond;
  }

  public void setMobileSecond(String mobileSecond) {
    this.mobileSecond = mobileSecond;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public int getOrdersCount() {
    return ordersCount;
  }

  public void setOrdersCount(int ordersCount) {
    this.ordersCount = ordersCount;
  }

  public int getDiscount() {
    return discount;
  }

  public void setDiscount(int discount) {
    this.discount = discount;
  }
}
