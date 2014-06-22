package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * Service measurement unit
 *
 * @author izerenev
 *         Date: 10.06.2014
 */
@Entity
@Table(name = "service_unit")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class ServiceUnit extends NamedCommonEntity {

  @Column(name = "code")
  private String code;

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }
}
