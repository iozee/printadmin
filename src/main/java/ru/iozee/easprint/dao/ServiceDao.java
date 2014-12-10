package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.Service;

import java.util.List;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class ServiceDao extends CommonDaoImpl<Service> {
  public List<Service> getAllServices() {
    return CriteriaUtils.listAndCast(createCriteria().add(Restrictions.isNull("parent")));
  }
}
