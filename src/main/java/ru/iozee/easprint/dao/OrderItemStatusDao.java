package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderItemStatus;

public interface OrderItemStatusDao extends CrudRepository<OrderItemStatus, Integer> {

  OrderItemStatus getStatusByCode(String status);

}
