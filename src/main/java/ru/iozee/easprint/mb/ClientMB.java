package ru.iozee.easprint.mb;

import org.springframework.stereotype.Component;
import ru.iozee.common.CommonMB;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@ManagedBean
@ViewScoped
@Component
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
