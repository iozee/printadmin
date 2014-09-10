package ru.iozee.easprint.model;

import ru.iozee.common.model.CommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 04.09.2014
 */
@Entity
@Table(name = "service_attribute_set_link")
@Access(AccessType.FIELD)
public class ServiceAttributeSetLink extends CommonEntity {

  @ManyToOne
  @JoinColumn(name = "attributeSet", nullable = false)
  private ServiceAttributeSet attributeSet;

  @ManyToOne
  @JoinColumn(name = "attribute", nullable = false)
  private ServiceAttribute attribute;

  @Column(name = "isRequired")
  private boolean isRequired;

  public ServiceAttributeSet getAttributeSet() {
    return attributeSet;
  }

  public void setAttributeSet(ServiceAttributeSet attributeSet) {
    this.attributeSet = attributeSet;
  }

  public ServiceAttribute getAttribute() {
    return attribute;
  }

  public void setAttribute(ServiceAttribute attribute) {
    this.attribute = attribute;
  }

  public boolean isRequired() {
    return isRequired;
  }

  public void setRequired(boolean isRequired) {
    this.isRequired = isRequired;
  }
}