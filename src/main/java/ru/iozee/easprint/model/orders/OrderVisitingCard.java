package ru.iozee.easprint.model.orders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.OrderItem;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 25.12.2014
 */
@Entity
@Table(name = "order_visiting_card")
@Access(AccessType.FIELD)
public class OrderVisitingCard extends CommonEntity {

  @OneToOne
  @JoinColumn(name = "orderItem", nullable = false)
  private OrderItem orderItem;

  @ManyToOne
  @JoinColumn(name = "material", nullable = false)
  private Material material;

  @Column(name = "width", nullable = false)
  private Integer width;

  @Column(name = "height", nullable = false)
  private Integer height;

  public OrderItem getOrderItem() {
    return orderItem;
  }

  public void setOrderItem(OrderItem orderItem) {
    this.orderItem = orderItem;
  }

  public Material getMaterial() {
    return material;
  }

  public void setMaterial(Material material) {
    this.material = material;
  }

  public Integer getWidth() {
    return width;
  }

  public void setWidth(Integer width) {
    this.width = width;
  }

  public Integer getHeight() {
    return height;
  }

  public void setHeight(Integer height) {
    this.height = height;
  }
}
