package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.OrderPrintWork;

public interface OrderPrintDao extends CrudRepository<OrderPrintWork, Integer> {
}
