package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Client;

import java.util.List;

/**
 * @author izerenev
 *         Date: 13.05.2014
 */
@PreAuthorize(SPELSecurityExpressions.MANAGER)
public interface ClientService extends CrudService<Client>, LazyViewService<Client> {

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  Client create(Client entity);

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void update(Client entity);

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  void delete(Client entity);

  @Override
  @PreAuthorize(SPELSecurityExpressions.MANAGER)
  Client getById(int id);

  @Override
  @PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
  List<Client> getAll();

}
