package ru.iozee.easprint.model;

import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Entity
@Table(name = "service_kind")
@Access(AccessType.FIELD)
public class ServiceKind extends NamedCommonEntity {

  @ManyToOne
  @JoinColumn(name = "parent")
  private ServiceKind parent;

  @Column(name = "code")
  private String code;

  public ServiceKind getParent() {
    return parent;
  }

  public void setParent(ServiceKind parent) {
    this.parent = parent;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }
}
