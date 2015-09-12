package ru.iozee.easprint.dao;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.querydsl.QueryDslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.Service;

import java.util.List;

public interface OrderDao extends CrudRepository<Order, Integer>, QueryDslPredicateExecutor<Order> {

  @Query("SELECT o FROM Order o INNER JOIN OrderItem oi ON o.id = oi.orderId WHERE oi.serviceId IN :services")
  List<Order> getOrderByServices(@Param("services") List<Service> services);

}
