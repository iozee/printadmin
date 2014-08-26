package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Entity
@Table(name = "service_attribute_density")
@Access(AccessType.FIELD)
public class ServiceAttributeDensity extends NamedCommonEntity {

  @Column(name = "density")
  private int density;

  public int getDensity() {
    return density;
  }

  public void setDensity(int density) {
    this.density = density;
  }
}
