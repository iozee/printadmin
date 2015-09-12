package ru.iozee.easprint.service;

import com.mysema.query.types.ExpressionUtils;
import com.mysema.query.types.Predicate;

public class QClientPredicateBuilder implements QPredicateBuilder<ClientCriteria> {

  private ClientCriteria criteria;

  public QClientPredicateBuilder(ClientCriteria criteria) {
    this.criteria = criteria;
  }

  @Override
  public Predicate getPredicate() {
    return ExpressionUtils.allOf(null, null);
  }

}
