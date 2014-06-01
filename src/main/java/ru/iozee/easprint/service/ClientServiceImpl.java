package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.iozee.common.dao.IozeeSortOrder;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.model.Client;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Map;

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
  public List<Client> getAllByCriteria(int first, int count, String sortField, IozeeSortOrder sortOrder, Map<String, Object> filters) {
    return dao.getAllByCriteria(first, count, sortField, sortOrder, filters);
  }

  @Override
  public void create(Client client) {
    dao.create(client);
  }

  @Override
  public int getClientsCount() {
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
}
