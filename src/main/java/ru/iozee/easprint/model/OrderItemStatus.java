package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Entity
@Table(name = "order_item_status")
@Access(AccessType.FIELD)
public class OrderItemStatus extends NamedCommonEntity {
  @Column(name = "code")
  private String code;

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }
}
