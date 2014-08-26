package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.ServiceAttributeColor;

/**
 * @author izerenev
 *         Date: 24.08.2014
 */
@Repository
public class ServiceAttributeColorDao extends CommonDaoImpl<ServiceAttributeColor> {
  public ServiceAttributeColor getColorByCode(String code) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("code", code)));
  }
}
