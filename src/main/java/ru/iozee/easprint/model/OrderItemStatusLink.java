package ru.iozee.easprint.model;

import org.hibernate.annotations.BatchSize;
import org.hibernate.annotations.Immutable;
import ru.iozee.common.model.NamedCommonEntity;
import ru.iozee.common.model.Role;

import javax.persistence.*;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Order item status transition
 *
 * @author izerenev
 *         Date: 15.12.2014
 */
@Entity
@Table(name = "order_item_status_link")
@Access(AccessType.FIELD)
@Immutable
public class OrderItemStatusLink extends NamedCommonEntity {

  @ManyToOne
  @JoinColumn(name = "orderItemStatusId", nullable = false)
  private OrderItemStatus orderItemStatus;

  /**
   * Next order item status
   */
  @ManyToOne
  @JoinColumn(name = "nextOrderItemStatusId", nullable = false)
  private OrderItemStatus nextStatus;

  /**
   * Transition security
   */
  @OneToMany(fetch = FetchType.LAZY, mappedBy = "orderItemStatusLink")
  @BatchSize(size = 2)
  private Set<OrderItemStatusLinkSecurity> orderItemStatusLinkSecurities;

  public OrderItemStatus getNextStatus() {
    return nextStatus;
  }

  public void setNextStatus(OrderItemStatus nextStatus) {
    this.nextStatus = nextStatus;
  }

  public Set<Role> getRoles() {
    if (orderItemStatusLinkSecurities.isEmpty()) {
      return Collections.emptySet();
    }
    Set<Role> roles = new HashSet<Role>(orderItemStatusLinkSecurities.size());
    for (OrderItemStatusLinkSecurity orderItemStatusLinkSecurity : orderItemStatusLinkSecurities) {
      roles.add(orderItemStatusLinkSecurity.getRole());
    }
    return roles;
  }
}