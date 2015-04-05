package ru.iozee.easprint.repositories;

import org.springframework.data.querydsl.QueryDslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.iozee.easprint.model.Order;

@Repository
public interface OrderDao extends CrudRepository<Order, Integer>, QueryDslPredicateExecutor<Order> {
}
