package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.common.dao.CriteriaDao;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderCriteria;

import java.util.List;

public interface OrderDao extends CrudRepository<Order, Integer>, CriteriaDao<Order, OrderCriteria> {

  List<Order> findByClient(Client client);

}
