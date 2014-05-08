package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.easprint.model.Client;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class ClientDao extends CommonDaoImpl<Client> {
  @Override
  protected Class<Client> getEntityClass() {
    return Client.class;
  }
}
