package ru.iozee.easprint.service;

public class ClientCriteria implements ICriteria {

  private String name;

  private String mobileFirst;

  private String phoneFirst;

  private String email;

  private Integer ordersCountFrom;

  private Integer ordersCountTo;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getMobileFirst() {
    return mobileFirst;
  }

  public void setMobileFirst(String mobileFirst) {
    this.mobileFirst = mobileFirst;
  }

  public String getPhoneFirst() {
    return phoneFirst;
  }

  public void setPhoneFirst(String phoneFirst) {
    this.phoneFirst = phoneFirst;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public Integer getOrdersCountFrom() {
    return ordersCountFrom;
  }

  public void setOrdersCountFrom(Integer ordersCountFrom) {
    this.ordersCountFrom = ordersCountFrom;
  }

  public Integer getOrdersCountTo() {
    return ordersCountTo;
  }

  public void setOrdersCountTo(Integer ordersCountTo) {
    this.ordersCountTo = ordersCountTo;
  }

  public void reset() {
    name = null;
    mobileFirst = null;
    phoneFirst = null;
    email = null;
    ordersCountFrom = null;
    ordersCountTo = null;
  }
}
