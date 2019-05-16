package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.OrderPrintWork;

public interface OrderPrintDao extends CrudRepository<OrderPrintWork, Integer> {
}
