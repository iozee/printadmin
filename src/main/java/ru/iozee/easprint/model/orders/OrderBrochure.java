package ru.iozee.easprint.model.orders;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;
import ru.iozee.easprint.model.Lamination;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.OrderItem;
import ru.iozee.easprint.model.OrderPrintWork;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
@Entity
@Table(name = "order_brochure")
@Access(AccessType.FIELD)
@PrimaryKeyJoinColumn(name = "id")
public class OrderBrochure extends OrderItem {

  @Column(name = "width", nullable = false)
  private Integer width;

  @Column(name = "height", nullable = false)
  private Integer height;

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

  @ManyToOne
  @JoinColumn(name = "coverLamination")
  private Lamination coverLamination;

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

  @ManyToOne
  @JoinColumn(name = "coverBackLamination")
  private Lamination coverBackLamination;

  public Integer getWidth() {
    return width;
  }

  public void setWidth(Integer rootWidth) {
    this.width = rootWidth;
  }

  public Integer getHeight() {
    return height;
  }

  public void setHeight(Integer rootHeight) {
    this.height = rootHeight;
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

  public Lamination getCoverLamination() {
    return coverLamination;
  }

  public void setCoverLamination(Lamination coverLamination) {
    this.coverLamination = coverLamination;
  }

  public Lamination getCoverBackLamination() {
    return coverBackLamination;
  }

  public void setCoverBackLamination(Lamination coverBackLamination) {
    this.coverBackLamination = coverBackLamination;
  }
}