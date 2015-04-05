package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderStatus;

public interface OrderStatusDao extends CrudRepository<OrderStatus, Integer> {
}
