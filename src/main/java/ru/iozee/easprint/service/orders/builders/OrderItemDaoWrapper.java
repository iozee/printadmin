package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.enums.ServiceEnum;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class OrderItemDaoWrapper {

  private EntityBuilder entityBuilder;

  private final OrderDataAggregator aggregator;

  private CommonDao dao;

  public OrderItemDaoWrapper(OrderDataAggregator aggregator, OrderDaoFactory orderDaoFactory) {
    this.aggregator = aggregator;
    init(aggregator, orderDaoFactory);
  }

  private void init(OrderDataAggregator aggregator, final OrderDaoFactory orderDaoFactory) {
    ServiceEnum service = ServiceEnum.valueOf(aggregator.getService().getCode());
    entityBuilder = EntityBuilderFactory.getBuilderByService(service);
    dao = orderDaoFactory.getDaoByService(service);
  }

  @SuppressWarnings("unchecked")
  public void create() throws Exception {
    dao.create(entityBuilder.buildEntity(aggregator));
  }

  @SuppressWarnings("unchecked")
  public void update() throws Exception {
    dao.update(entityBuilder.buildEntity(aggregator));
  }
}
