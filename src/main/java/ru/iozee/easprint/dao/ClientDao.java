package ru.iozee.easprint.dao;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.utils.CriteriaUtils;
import ru.iozee.easprint.model.Client;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class ClientDao extends CommonDaoImpl<Client> {
  public Client getClientByName(String name) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("name", name)));
  }
}
