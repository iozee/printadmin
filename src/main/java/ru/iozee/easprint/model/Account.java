package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;

/**
 * @author izerenev
 *         Date: 03.09.2014
 */
@Entity
@Table(name = "account")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class Account extends NamedCommonEntity {

  @Column(name = "enabled" , nullable = false)
  private boolean enabled;

  public boolean isEnabled() {
    return enabled;
  }

  public void setEnabled(boolean enabled) {
    this.enabled = enabled;
  }
}
