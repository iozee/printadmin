package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.orders.OrderVisitingCard;

public interface OrderVisitingCardDao extends CrudRepository<OrderVisitingCard, Integer> {
}
