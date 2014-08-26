package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Entity
@Table(name = "service_attribute_color")
@Access(AccessType.FIELD)
public class ServiceAttributeColor extends NamedCommonEntity {

  @Column(name = "description")
  private String description;

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }
}
