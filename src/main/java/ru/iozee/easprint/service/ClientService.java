package ru.iozee.easprint.service;

import ru.iozee.common.dao.IozeeSortOrder;
import ru.iozee.easprint.model.Client;

import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 13.05.2014
 */
public interface ClientService {
  List<Client> getAll();

  List<Client> getAllByCriteria(int first, int count, String sortField, IozeeSortOrder sortOrder, Map<String, Object> filters);

  void create(Client client);

  int getClientsCount();

  void update(Client client);

  void delete(Client client);
}
