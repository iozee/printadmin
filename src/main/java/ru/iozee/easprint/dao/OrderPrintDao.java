package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.OrderPrintWork;

/**
 * @author izerenev
 *         Date: 29.09.2014
 */
@Repository
public class OrderPrintDao extends HibernateDaoImpl<OrderPrintWork> {
}
