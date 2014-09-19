package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 22.08.2014
 */
@Entity
@Table(name = "material")
@Access(AccessType.FIELD)
public class Material extends NamedCommonEntity {

  @Column(name = "price")
  private Double price;

  @Column(name = "width")
  private int width;

  @Column(name = "height")
  private int height;

  public Double getPrice() {
    return price;
  }

  public void setPrice(Double price) {
    this.price = price;
  }

  public int getWidth() {
    return width;
  }

  public void setWidth(int width) {
    this.width = width;
  }

  public int getHeight() {
    return height;
  }

  public void setHeight(int height) {
    this.height = height;
  }
}
