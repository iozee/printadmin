package ru.iozee.easprint.model.orders;

import org.hibernate.annotations.*;
import org.hibernate.annotations.CascadeType;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderLaminationWork;
import ru.iozee.easprint.model.OrderPrintWork;

import javax.persistence.*;
import javax.persistence.AccessType;
import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
@Entity
@Table(name = "order_notebook")
@Access(AccessType.FIELD)
public class OrderNotebook extends CommonEntity {

  @OneToOne
  @JoinColumn(name = "orderItem", nullable = false)
  private OrderItem orderItem;

  @Column(name = "rootWidth", nullable = false)
  private Integer rootWidth;

  @Column(name = "rootHeight", nullable = false)
  private Integer rootHeight;

  @ManyToOne
  @JoinColumn(name = "coverMaterial", nullable = false)
  private Material coverMaterial;

  @OneToOne
  @JoinColumn(name = "coverFacePrint", nullable = false)
  @Cascade(CascadeType.SAVE_UPDATE)
  private OrderPrintWork coverFacePrint;

  @OneToOne
  @JoinColumn(name = "coverBackPrint", nullable = false)
  @Cascade(CascadeType.SAVE_UPDATE)
  private OrderPrintWork coverBackPrint;

  @OneToOne
  @JoinColumn(name = "coverLamination")
  @Cascade(CascadeType.SAVE_UPDATE)
  private OrderLaminationWork coverLamination;

  @OneToOne
  @JoinColumn(name = "coverBackLamination")
  @Cascade(CascadeType.SAVE_UPDATE)
  private OrderLaminationWork coverBackLamination;

  @ManyToOne
  @JoinColumn(name = "blockMaterial", nullable = false)
  private Material blockMaterial;

  @Column(name = "blockPageCount", nullable = false)
  private Integer blockPageCount;

  @ManyToOne
  @JoinColumn(name = "coverBackMaterial", nullable = false)
  private Material coverBackMaterial;

  @OneToOne
  @JoinColumn(name = "coverBackFacePrint", nullable = false)
  @Cascade(CascadeType.SAVE_UPDATE)
  private OrderPrintWork coverBackFacePrint;

  @OneToOne
  @JoinColumn(name = "coverBackBackPrint", nullable = false)
  @Cascade(CascadeType.SAVE_UPDATE)
  private OrderPrintWork coverBackBackPrint;

  public Integer getRootWidth() {
    return rootWidth;
  }

  public void setRootWidth(Integer rootWidth) {
    this.rootWidth = rootWidth;
  }

  public Integer getRootHeight() {
    return rootHeight;
  }

  public void setRootHeight(Integer rootHeight) {
    this.rootHeight = rootHeight;
  }

  public Material getCoverMaterial() {
    return coverMaterial;
  }

  public void setCoverMaterial(Material coverMaterial) {
    this.coverMaterial = coverMaterial;
  }

  public OrderPrintWork getCoverFacePrint() {
    return coverFacePrint;
  }

  public void setCoverFacePrint(OrderPrintWork coverFacePrint) {
    this.coverFacePrint = coverFacePrint;
  }

  public OrderPrintWork getCoverBackPrint() {
    return coverBackPrint;
  }

  public void setCoverBackPrint(OrderPrintWork coverBackPrint) {
    this.coverBackPrint = coverBackPrint;
  }

  public Material getBlockMaterial() {
    return blockMaterial;
  }

  public void setBlockMaterial(Material blockMaterial) {
    this.blockMaterial = blockMaterial;
  }

  public Integer getBlockPageCount() {
    return blockPageCount;
  }

  public void setBlockPageCount(Integer blockPageCount) {
    this.blockPageCount = blockPageCount;
  }

  public Material getCoverBackMaterial() {
    return coverBackMaterial;
  }

  public void setCoverBackMaterial(Material coverBackMaterial) {
    this.coverBackMaterial = coverBackMaterial;
  }

  public OrderPrintWork getCoverBackFacePrint() {
    return coverBackFacePrint;
  }

  public void setCoverBackFacePrint(OrderPrintWork coverBackFacePrint) {
    this.coverBackFacePrint = coverBackFacePrint;
  }

  public OrderPrintWork getCoverBackBackPrint() {
    return coverBackBackPrint;
  }

  public void setCoverBackBackPrint(OrderPrintWork coverBackBackPrint) {
    this.coverBackBackPrint = coverBackBackPrint;
  }

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public OrderLaminationWork getCoverLamination() {
    return coverLamination;
  }

  public void setCoverLamination(OrderLaminationWork coverLamination) {
    this.coverLamination = coverLamination;
  }

  public OrderLaminationWork getCoverBackLamination() {
    return coverBackLamination;
  }

  public void setCoverBackLamination(OrderLaminationWork coverBackLamination) {
    this.coverBackLamination = coverBackLamination;
  }
}