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
public class NoteCreator extends AbstractCreator {
  public NoteCreator(Map<IService, CommonDao> daoMap, OrderDataAggregator aggregator) {
    super(daoMap, aggregator);
  }

  @Override
  protected CommonEntity getEntityToCreate() {
    return null;
  }
}
