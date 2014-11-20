package ru.iozee.easprint.model;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import ru.iozee.common.model.NamedCommonEntity;

import javax.persistence.*;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Entity
@Table(name = "order_status")
@Access(AccessType.FIELD)
@Cache(usage = CacheConcurrencyStrategy.READ_ONLY)
public class OrderStatus extends NamedCommonEntity {

  @Column(name = "code")
  private String code;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "order_status_link",
      joinColumns = {@JoinColumn(name = "orderStatusId")},
      inverseJoinColumns = {@JoinColumn(name = "previousStatusId")})
  private Set<OrderStatus> previousStatuses;

  @ManyToMany(fetch = FetchType.LAZY)
  @JoinTable(name = "order_status_link",
      joinColumns = {@JoinColumn(name = "previousStatusId")},
      inverseJoinColumns = {@JoinColumn(name = "orderStatusId")})
  private Set<OrderStatus> nextStatuses;

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public Set<OrderStatus> getPreviousStatuses() {
    return previousStatuses;
  }

  public void setPreviousStatuses(Set<OrderStatus> previousStatuses) {
    this.previousStatuses = previousStatuses;
  }

  public Set<OrderStatus> getNextStatuses() {
    return nextStatuses;
  }

  public void setNextStatuses(Set<OrderStatus> nextStatuses) {
    this.nextStatuses = nextStatuses;
  }
}
