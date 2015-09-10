package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderItem;

public interface OrderItemDao extends CrudRepository<OrderItem, Integer>, OrderItemDaoSpec {
}
