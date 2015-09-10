package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.easprint.model.Client;

import java.util.List;

@PreAuthorize(SPELSecurityExpressions.MANAGER)
public interface ClientService {

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  Client create(Client entity);

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void update(Client entity);

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void delete(Client entity);

  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  Client getById(int id);

  @PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
  Iterable<Client> getAll();

  List<Client> getAllByCriteria(ClientCriteria criteria);

  int getCountByCriteria(ClientCriteria criteria);

}
