package ru.iozee.easprint.model;

import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import org.hibernate.annotations.Cache;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 04.09.2014
 */
@Entity
@Table(name = "service_attribute")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class ServiceAttribute extends NamedCommonEntity {

  @Column(name = "code")
  private String code;

  @Column(name = "isRequired")
  private boolean isRequired;

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public boolean isRequired() {
    return isRequired;
  }

  public void setRequired(boolean isRequired) {
    this.isRequired = isRequired;
  }
}