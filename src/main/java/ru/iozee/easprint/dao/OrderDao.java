package ru.iozee.easprint.dao;

import org.springframework.data.querydsl.QueryDslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import ru.iozee.common.dao.CriteriaDao;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderCriteria;

import java.util.List;

// QueryDslPredicateExecutor won't work - Spring Data uses old QueryDSL classes
public interface OrderDao extends CrudRepository<Order, Integer>, CriteriaDao<Order, OrderCriteria>, QueryDslPredicateExecutor<Order> {

  List<Order> findByClient(Client client);

}
