package ru.iozee.easprint.service;

import com.google.common.base.Strings;
import com.mysema.query.types.ExpressionUtils;
import com.mysema.query.types.Predicate;
import ru.iozee.easprint.model.QOrder;

public class QOrderPredicateBuilder implements QPredicateBuilder<OrderCriteria> {

  private OrderCriteria criteria;

  public QOrderPredicateBuilder(OrderCriteria criteria) {
    this.criteria = criteria;
  }

  @Override
  public Predicate getPredicate() {
    return ExpressionUtils.allOf(
        orderIdPredicate(),
        datePredicate(),
        costPredicate(),
        clientPredicate(),
        statusPredicate()
    );
  }

  private Predicate orderIdPredicate() {
    if (!Strings.isNullOrEmpty(criteria.getOrderId())) {
      return QOrder.order.orderId.containsIgnoreCase(criteria.getOrderId());
    }
    return null;
  }

  private Predicate datePredicate() {
    if (criteria.getStartDate() != null && criteria.getEndDate() != null) {
      return QOrder.order.dateCreated.between(criteria.getStartDate(), criteria.getEndDate());
    }
    if (criteria.getStartDate() != null) {
      return QOrder.order.dateCreated.goe(criteria.getStartDate());
    }
    if (criteria.getEndDate() != null) {
      return QOrder.order.dateCreated.loe(criteria.getEndDate());
    }
    return null;
  }

  private Predicate costPredicate() {
    if (criteria.getCostFrom() != null && criteria.getCostTo() != null) {
      return QOrder.order.cost.between(criteria.getCostFrom(), criteria.getCostTo());
    }
    if (criteria.getCostFrom() != null) {
      return QOrder.order.cost.goe(criteria.getCostFrom());
    }
    if (criteria.getCostTo() != null) {
      return QOrder.order.cost.goe(criteria.getCostTo());
    }
    return null;
  }

  private Predicate clientPredicate() {
    if (criteria.getClient() != null) {
      return QOrder.order.client.eq(criteria.getClient());
    }
    return null;
  }

  private Predicate statusPredicate() {
    if (criteria.getStatus() != null) {
      switch (criteria.getStatus()) {
        case NEW:
          return QOrder.order.readiness.eq((byte) 0);
        case IN_WORK:
          return QOrder.order.readiness.between((byte) 1, (byte) 99);
        case COMPLETE:
          return QOrder.order.readiness.eq((byte) 100);
      }
    }
    return null;
  }

}
