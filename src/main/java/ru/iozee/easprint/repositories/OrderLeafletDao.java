package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.orders.OrderLeaflet;

public interface OrderLeafletDao extends CrudRepository<OrderLeaflet, Integer> {
}
