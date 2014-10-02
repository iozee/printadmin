package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 29.09.2014
 */
@Entity
@Table(name = "order_print_work")
@Access(AccessType.FIELD)
public class OrderPrint extends CommonEntity {

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "orderItem")
  private OrderItem orderItem;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "service")
  private Service service;

  @Column(name = "faceSide")
  private boolean faceSide;

  @Column(name = "noPrint")
  private boolean noPrint;

  @Column(name = "fullColor")
  private boolean fullColor;

  @Column(name = "bw")
  private boolean bw;

  @Column(name = "c")
  private boolean c;

  @Column(name = "m")
  private boolean m;

  @Column(name = "y")
  private boolean y;

  @Column(name = "k")
  private boolean k;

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

  public boolean isNoPrint() {
    return noPrint;
  }

  public void setNoPrint(boolean noPrint) {
    this.noPrint = noPrint;
  }

  public boolean isFullColor() {
    return fullColor;
  }

  public void setFullColor(boolean fullColor) {
    this.fullColor = fullColor;
  }

  public boolean isBw() {
    return bw;
  }

  public void setBw(boolean bw) {
    this.bw = bw;
  }

  public boolean isC() {
    return c;
  }

  public void setC(boolean c) {
    this.c = c;
  }

  public boolean isM() {
    return m;
  }

  public void setM(boolean m) {
    this.m = m;
  }

  public boolean isY() {
    return y;
  }

  public void setY(boolean y) {
    this.y = y;
  }

  public boolean isK() {
    return k;
  }

  public void setK(boolean k) {
    this.k = k;
  }

  public boolean isFaceSide() {
    return faceSide;
  }

  public void setFaceSide(boolean faceSide) {
    this.faceSide = faceSide;
  }
}