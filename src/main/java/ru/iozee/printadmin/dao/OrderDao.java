package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.Client;
import ru.iozee.printadmin.model.Order;
import ru.iozee.printadmin.service.OrderCriteria;

import java.util.List;

// QueryDslPredicateExecutor won't work - Spring Data uses old QueryDSL classes
public interface OrderDao extends CrudRepository<Order, Integer>, CriteriaDao<Order, OrderCriteria>//, QueryDslPredicateExecutor<Order>
{

    List<Order> findByClient(Client client);

}
