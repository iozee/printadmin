package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.orders.OrderNotebook;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
@Repository
public class OrderNotebookDao extends HibernateDaoImpl<OrderNotebook> {
}
