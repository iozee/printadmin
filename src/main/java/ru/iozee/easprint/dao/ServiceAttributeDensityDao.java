package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.ServiceAttributeDensity;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Repository
public class ServiceAttributeDensityDao extends CommonDaoImpl<ServiceAttributeDensity> {
  public ServiceAttributeDensity getDensityByValue(String density) {
    return CriteriaUtils.getAndCast(createCriteria().add(Restrictions.eq("density", Integer.valueOf(density))));
  }
}
