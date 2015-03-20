package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Named
@ViewScoped
public class ClientMB implements Serializable {

  private Client client;

  private String mobileFirst;

  private ClientService clientService;

  @PostConstruct
  public void init() {
    clientService = MyBeansFactory.getInstance().getClientService();
  }

  public void setClient(Client client) {
    this.client = client;
  }

  public String getMobileFirst() {
    return mobileFirst;
  }

  public void setMobileFirst(String mobileFirst) {
    this.mobileFirst = mobileFirst;
  }

  public Client getClient() {
    if (client == null) {
      resetEntity();
    }
    return client;
  }

  public void createClient() {
    if (client == null) {
      ViewUtils.showError();
      return;
    }
    clientService.create(client);
    RequestContext.getCurrentInstance().execute("PF('addClientDialog').hide();");
    ViewUtils.showMessage("Клиент добавлен в базу данных");
  }

  public void updateClient() {
    if (client == null) {
      ViewUtils.showError();
      return;
    }
    clientService.update(client);
    ViewUtils.changesSavedMessage();
  }

  public void resetEntity() {
    client = new Client();
  }

  public void deleteClient() {
    if (client == null) {
      ViewUtils.showError();
      return;
    }
    clientService.delete(client);
    ViewUtils.showMessage("Информация о клиенте удалена");
  }

  public List<Client> getAllClients() {
    return clientService.getAll();
  }
}
