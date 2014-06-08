package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Client;

/**
 * @author izerenev
 *         Date: 13.05.2014
 */
public interface ClientService extends CrudService<Client>, LazyViewService<Client> {
  Client getClientByName(String name);
}
