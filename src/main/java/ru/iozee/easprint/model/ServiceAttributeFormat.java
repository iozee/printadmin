package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Entity
@Table(name = "service_attribute_format")
@Access(AccessType.FIELD)
public class ServiceAttributeFormat extends NamedCommonEntity {

  @Column(name = "size")
  private String size;

  public String getSize() {
    return size;
  }

  public void setSize(String size) {
    this.size = size;
  }
}
