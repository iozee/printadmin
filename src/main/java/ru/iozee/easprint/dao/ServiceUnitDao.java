package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.ServiceUnit;

/**
 * @author izerenev
 *         Date: 10.06.2014
 */
@Repository
public class ServiceUnitDao extends CommonDaoImpl<ServiceUnit> {
  public ServiceUnit getUnitByCode(String name) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("code", name)));
  }
}
