package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.model.Client;

import javax.transaction.Transactional;
import java.util.List;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Service
@Transactional
public class ClientServiceImpl implements ClientService {
  @Autowired
  private ClientDao dao;

  public ClientDao getDao() {
    return dao;
  }

  public void setDao(ClientDao dao) {
    this.dao = dao;
  }

  @Override
  public List<Client> getAll() {
    return dao.getAll();
  }

  @Override
  public List<Client> getAllByCriteria(DataGridSortWrapper wrapper) {
    return dao.getAllByCriteria(wrapper);
  }

  @Override
  public Client create(Client client) {
    return dao.create(client);
  }

  @Override
  public int getAllCount() {
    return dao.getAllRowCount();
  }

  @Override
  public void update(Client client) {
    dao.update(client);
  }

  @Override
  public void delete(Client client) {
    dao.delete(client);
  }

  @Override
  public Client getClientByName(String name) {
    return dao.getClientByName(name);
  }
}
