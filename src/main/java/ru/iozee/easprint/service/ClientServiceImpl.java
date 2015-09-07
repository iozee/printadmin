package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.dao.ClientDaoImpl;
import ru.iozee.easprint.model.Client;

import java.io.Serializable;
import java.util.List;

@Service
@Transactional
public class ClientServiceImpl implements ClientService, Serializable {

  @Autowired
  private ClientDaoImpl dao;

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
  public List<Client> getAllByCriteria(ClientCriteria criteria) {
    return dao.getAllByCriteria(criteria);
  }

  @Override
  public int getCountByCriteria(ClientCriteria criteria) {
    return dao.getCountByCriteria(criteria);
  }

  @Override
  public Client create(Client client) {
    return dao.create(client);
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
