package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * @author izerenev
 *         Date: 13.10.2014
 */
@Entity
@Table(name = "lamination")
@Access(AccessType.FIELD)
public class Lamination extends NamedCommonEntity {

  @Column(name = "price")
  private BigDecimal price;

  public BigDecimal getPrice() {
    return price;
  }

  public void setPrice(BigDecimal price) {
    this.price = price;
  }
}