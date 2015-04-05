package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.orders.OrderNotebook;

public interface OrderNotebookDao extends CrudRepository<OrderNotebook, Integer> {
}
