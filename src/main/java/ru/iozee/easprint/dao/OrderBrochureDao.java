package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.orders.OrderBrochure;

/**
 * @author izerenev
 *         Date: 25.12.2014
 */
@Repository
public class OrderBrochureDao extends HibernateDaoImpl<OrderBrochure> {
}
