package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.model.Client;

import java.io.Serializable;
import java.util.List;

@Service
@Transactional
public class ClientServiceImpl implements ClientService, Serializable {

  @Autowired
  private ClientDao dao;

  @Override
  public Client getById(int id) {
    return dao.findOne(id);
  }

  @Override
  @Transactional(readOnly = true)
  public Iterable<Client> getAll() {
    return dao.findAll();
  }

  @Override
  public List<Client> getAllByCriteria(ClientCriteria criteria) {
    return (List<Client>) dao.findAll(new QClientPredicateBuilder(criteria).getPredicate());
  }

  @Override
  public int getCountByCriteria(ClientCriteria criteria) {
    return (int) dao.count(new QClientPredicateBuilder(criteria).getPredicate());
  }

  @Override
  public Client create(Client client) {
    return dao.save(client);
  }

  @Override
  public void update(Client client) {
    dao.save(client);
  }

  @Override
  public void delete(Client client) {
    dao.delete(client);
  }

}
