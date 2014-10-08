package ru.iozee.easprint.model.orders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.OrderPrint;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
@Entity
@Table(name = "order_notebook")
@Access(AccessType.FIELD)
public class OrderNotebook extends CommonEntity {

  @Column(name = "rootWidth", nullable = false)
  private Integer rootWidth;

  @Column(name = "rootHeight", nullable = false)
  private Integer rootHeight;

  @ManyToOne
  @JoinColumn(name = "coverMaterial", nullable = false)
  private Material coverMaterial;

  @OneToOne
  @JoinColumn(name = "coverFacePrint", nullable = false)
  private OrderPrint coverFacePrint;

  @OneToOne
  @JoinColumn(name = "coverBackPrint", nullable = false)
  private OrderPrint coverBackPrint;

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
  private OrderPrint coverBackFacePrint;

  @OneToOne
  @JoinColumn(name = "coverBackBackPrint", nullable = false)
  private OrderPrint coverBackBackPrint;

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

  public OrderPrint getCoverFacePrint() {
    return coverFacePrint;
  }

  public void setCoverFacePrint(OrderPrint coverFacePrint) {
    this.coverFacePrint = coverFacePrint;
  }

  public OrderPrint getCoverBackPrint() {
    return coverBackPrint;
  }

  public void setCoverBackPrint(OrderPrint coverBackPrint) {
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

  public OrderPrint getCoverBackFacePrint() {
    return coverBackFacePrint;
  }

  public void setCoverBackFacePrint(OrderPrint coverBackFacePrint) {
    this.coverBackFacePrint = coverBackFacePrint;
  }

  public OrderPrint getCoverBackBackPrint() {
    return coverBackBackPrint;
  }

  public void setCoverBackBackPrint(OrderPrint coverBackBackPrint) {
    this.coverBackBackPrint = coverBackBackPrint;
  }
}