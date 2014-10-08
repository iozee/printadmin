package ru.iozee.easprint.view.orders.creators;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.view.orders.enums.IService;
import ru.iozee.easprint.view.orders.enums.ServiceEnum;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class CommonCreator {

  private ICreator creator;

  private OrderDataAggregator aggregator;

  Map<IService, CommonDao> daoMap;

  private CommonDao dao;

  public CommonCreator(OrderDataAggregator aggregator, Map<IService, CommonDao> daoMap) {
    this.daoMap = daoMap;
    creator = getCreatorByService(aggregator.getService());
    dao = daoMap.get(ServiceEnum.getByValue(aggregator.getService().getCode()));
    if (dao == null) {
      throw new IllegalArgumentException("Dao not found by code: " + aggregator.getService().getCode());
    }
    this.aggregator = aggregator;
  }

  public void create() {
    dao.create(creator.create(aggregator));
  }

  private ICreator getCreatorByService(Service service) {
    switch (ServiceEnum.getByValue(service.getCode())) {
      case NOTEBOOK:
        return new NotebookCreator(daoMap);
      default:
        throw new IllegalArgumentException();
    }
  }
}
