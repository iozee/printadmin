package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderStatus;

public interface OrderStatusDao extends CrudRepository<OrderStatus, Integer> {

  OrderStatus findByCode(String code);

}
