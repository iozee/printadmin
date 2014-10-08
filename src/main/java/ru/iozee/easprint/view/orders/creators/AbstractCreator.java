package ru.iozee.easprint.view.orders.creators;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.enums.IService;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 08.10.2014
 */
public abstract class AbstractCreator {

  private Map<IService, CommonDao> daoMap;

  private CommonDao dao;

  private OrderDataAggregator aggregator;

  public AbstractCreator(Map<IService, CommonDao> daoMap, OrderDataAggregator aggregator) {
    this.daoMap = daoMap;
    this.aggregator = aggregator;
  }

  public void create() {
    dao.create(getEntityToCreate());
  }

  protected abstract CommonEntity getEntityToCreate();
}
