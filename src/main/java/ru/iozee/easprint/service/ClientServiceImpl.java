package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.CommonCriteria;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.model.Client;

import java.io.Serializable;
import java.util.List;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Service
@Transactional
public class ClientServiceImpl implements ClientService, Serializable {

  @Autowired
  private ClientDao dao;

  @Override
  public Client getById(int id) {
    return dao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Client> getAll() {
    return dao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public List<Client> getAllByCriteria(CommonCriteria criteria) {
    return dao.getByCriteria(criteria);
  }

  @Override
  public Client create(Client client) {
    return dao.create(client);
  }

  @Override
  @Transactional(readOnly = true)
  public int getObjectsCount(CommonCriteria сriteria) {
    return dao.getCountByCriteria(сriteria);
  }

  @Override
  public void update(Client client) {
    dao.update(client);
  }

  @Override
  public void delete(Client client) {
    dao.delete(client);
  }

}
