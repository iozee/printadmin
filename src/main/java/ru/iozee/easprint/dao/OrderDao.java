package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;

import java.util.List;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class OrderDao extends CommonDaoImpl<Order> {
  public List<Order> getOrdersByClient(Client client) {
    return CriteriaUtils.listAndCast(getCriteria().add(Restrictions.eq("client", client)));
  }
}
