package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.orders.OrderVisitingCard;

public interface OrderVisitingCardDao extends CrudRepository<OrderVisitingCard, Integer> {
}
