package ru.iozee.easprint.service;

import com.mysema.query.types.Predicate;

public interface QPredicateBuilder<Criteria extends ICriteria> {

  Predicate getPredicate();

}
