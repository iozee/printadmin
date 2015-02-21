package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Immutable;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Entity
@Table(name = "order_status")
@Access(AccessType.FIELD)
@Immutable
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class OrderStatus extends NamedCommonEntity {

  @Column(name = "code")
  private String code;

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

}
