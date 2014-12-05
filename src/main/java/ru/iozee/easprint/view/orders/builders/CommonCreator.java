package ru.iozee.easprint.view.orders.builders;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.easprint.dao.DaoHolder;
import ru.iozee.easprint.view.orders.OrderDataAggregator;
import ru.iozee.easprint.enums.ServiceEnum;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class CommonCreator {

  private EntityBuilder entityBuilder;

  private final OrderDataAggregator aggregator;

  private CommonDao dao;

  public CommonCreator(OrderDataAggregator aggregator, DaoHolder daoHolder) {
    this.aggregator = aggregator;
    init(aggregator, daoHolder);
  }

  private void init(OrderDataAggregator aggregator, DaoHolder daoHolder) {
    switch (ServiceEnum.getByValue(aggregator.getService().getCode())) {
      case NOTEBOOK:
        dao = daoHolder.getOrderNotebookDao();
        entityBuilder = new NotebookBuilder();
        break;
      default:
        throw new IllegalArgumentException();
    }
  }

  @SuppressWarnings("unchecked")
  public void create() {
    dao.create(entityBuilder.buildEntity(aggregator));
  }
}
