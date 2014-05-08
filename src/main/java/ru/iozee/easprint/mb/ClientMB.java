package ru.iozee.easprint.mb;

import ru.iozee.common.CommonMB;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.Resource;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
public class ClientMB extends CommonMB<Client, ClientService> {
  @Resource
  @Override
  public void setService(ClientService clientService) {
    service = clientService;
  }

  @Override
  public Class<Client> getClazz() {
    return Client.class;
  }
}
