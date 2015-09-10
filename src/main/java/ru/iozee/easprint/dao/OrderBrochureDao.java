package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.orders.OrderBrochure;

public interface OrderBrochureDao extends CrudRepository<OrderBrochure, Integer> {
}
