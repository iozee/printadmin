package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.Order;

public interface OrderDao extends CrudRepository<Order, Integer> {
}
