package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.orders.OrderVisitingCard;

public interface OrderVisitingCardDao extends CrudRepository<OrderVisitingCard, Integer> {
}
