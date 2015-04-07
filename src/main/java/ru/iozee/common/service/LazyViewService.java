package ru.iozee.common.service;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.criteria.hibernate.CommonHibernateCriteria;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface LazyViewService<Entity extends CommonEntity> {

  List<Entity> getAllByCriteria(CommonHibernateCriteria criteria);

  int getObjectsCount(CommonHibernateCriteria criteria);

}
