package ru.iozee.easprint.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;
import ru.iozee.common.criteria.QClientRepository;
import ru.iozee.common.dao.HibernateDaoImpl;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientCriteria;

import java.util.List;

@Repository
public class ClientDaoImpl extends HibernateDaoImpl<Client> implements ClientDao {

  @Autowired
  @Lazy
  private QClientRepository clientRepository;

  @Override
  public List<Client> getAllByCriteria(ClientCriteria criteria) {
    return clientRepository.getAllByCriteria(criteria);
  }

  @Override
  public int getCountByCriteria(ClientCriteria criteria) {
    return clientRepository.getCountByCriteria(criteria);
  }
}
