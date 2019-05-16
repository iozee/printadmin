package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.orders.OrderLeaflet;

public interface OrderLeafletDao extends CrudRepository<OrderLeaflet, Integer> {
}
