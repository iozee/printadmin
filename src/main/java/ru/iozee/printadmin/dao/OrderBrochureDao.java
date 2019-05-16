package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.orders.OrderBrochure;

public interface OrderBrochureDao extends CrudRepository<OrderBrochure, Integer> {
}
