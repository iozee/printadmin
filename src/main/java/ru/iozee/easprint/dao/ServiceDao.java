package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.easprint.model.Service;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class ServiceDao extends CommonDaoImpl<Service> {
  @Override
  protected Class<Service> getEntityClass() {
    return Service.class;
  }
}
