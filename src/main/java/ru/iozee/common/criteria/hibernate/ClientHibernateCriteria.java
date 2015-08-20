package ru.iozee.common.criteria.hibernate;

import ru.iozee.common.criteria.IClientCriteria;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
@Deprecated
public final class ClientHibernateCriteria extends CommonHibernateCriteria<Client> implements IClientCriteria {

  public ClientHibernateCriteria(LazyViewService<Client> service) {
    super(service);
  }

  public ClientHibernateCriteria(ClientService service, int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    super(service, firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  @Override
  public void addNameCondition(String name) {
    addContainsCondition("name", name);
  }

  @Override
  public void addMobileFirstCondition(String mobileFirst) {
    addCondition("mobileFirst", mobileFirst);
  }

  @Override
  public void addPhoneFirstCondition(String phoneFirst) {
    addCondition("phoneFirst", phoneFirst);
  }

  @Override
  public void addEmailCondition(String email) {
    addContainsCondition("email", email);
  }

  @Override
  public void addOrdersCountBetweenCondition(Integer ordersCountFrom, Integer ordersCountTo) {
    addBetweenCondition("ordersCount", ordersCountFrom, ordersCountTo);
  }

  @Override
  public void addOrdersCountFromCondition(Integer ordersCountFrom) {
    addGreaterEqualCondition("ordersCount", ordersCountFrom);
  }

  @Override
  public void addOrdersCountToCondition(Integer ordersCountTo) {
    addLessEqualCondition("ordersCount", ordersCountTo);
  }
}
