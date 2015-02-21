package ru.iozee.easprint.model;

import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.SelectBeforeUpdate;
import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 13.10.2014
 */
@Entity
@Table(name = "order_lamination_work")
@Access(AccessType.FIELD)
@DynamicUpdate
@SelectBeforeUpdate
public class OrderLaminationWork extends CommonEntity implements IWork {

  @OneToOne
  @JoinColumn(name = "orderItem", nullable = false)
  private OrderItem orderItem;

  /**
   * о чем речь: лицевая сторона или оборотная
   */
  @Column(name = "isFaceSide")
  private boolean isFaceSide;

  /**
   * двусторонняя ламинация
   */
  @Column(name = "isBothSide")
  private boolean isBothSide;

  /**
   * Ссылка на вид ламинации
   */
  @ManyToOne
  @JoinColumn(name = "lamination", nullable = false)
  private Lamination lamination;

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public Lamination getLamination() {
    return lamination;
  }

  public void setLamination(Lamination coverLamination) {
    this.lamination = coverLamination;
  }

  public boolean isFaceSide() {
    return isFaceSide;
  }

  public void setFaceSide(boolean isFaceSide) {
    this.isFaceSide = isFaceSide;
  }

  public boolean isBothSide() {
    return isBothSide;
  }

  public void setBothSide(boolean isBothSide) {
    this.isBothSide = isBothSide;
  }
}