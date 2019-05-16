package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.OrderItem;

public interface OrderItemDao extends CrudRepository<OrderItem, Integer>, OrderItemDaoSpec {
}
