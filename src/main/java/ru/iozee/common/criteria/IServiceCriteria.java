package ru.iozee.common.criteria;

import ru.iozee.easprint.model.Service;

public interface IServiceCriteria extends ICommonCriteria<Service> {

  IServiceCriteria addOrderByOrderItemsCountCondition();

}
