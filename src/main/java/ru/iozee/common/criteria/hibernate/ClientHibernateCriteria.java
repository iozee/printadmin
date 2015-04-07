package ru.iozee.common.criteria.hibernate;

import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public final class ClientHibernateCriteria extends CommonHibernateCriteria<Client> {

  public ClientHibernateCriteria(LazyViewService<Client> service) {
    super(service);
  }

  public ClientHibernateCriteria(ClientService service, int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(service, firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  public void addNameCondition(String name) {
    addContainsCondition("name", name);
  }

  public void addMobileFirstCondition(String mobileFirst) {
    addCondition("mobileFirst", mobileFirst);
  }

  public void addPhoneFirstCondition(String phoneFirst) {
    addCondition("phoneFirst", phoneFirst);
  }

  public void addEmailCondition(String email) {
    addContainsCondition("email", email);
  }

  public void addOrdersCountBetweenCondition(Integer ordersCountFrom, Integer ordersCountTo) {
    addBetweenCondition("ordersCount", ordersCountFrom, ordersCountTo);
  }

  public void addOrdersCountFromCondition(Integer ordersCountFrom) {
    addGreaterEqualCondition("ordersCount", ordersCountFrom);
  }

  public void addOrdersCountToCondition(Integer ordersCountTo) {
    addLessEqualCondition("ordersCount", ordersCountTo);
  }
}
