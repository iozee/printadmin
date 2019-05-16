package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.orders.OrderNotebook;

public interface OrderNotebookDao extends CrudRepository<OrderNotebook, Integer> {
}
