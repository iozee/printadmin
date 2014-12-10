package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.criteria.MyCriteria;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@ManagedBean
@ViewScoped
public class ClientMB {

  private Client client;

  @ManagedProperty(value = "#{clientService}")
  private ClientService clientService;

  private LazyDataModel<Client> lazyDataModel;

  public void setClient(Client client) {
    this.client = client;
  }

  public ClientService getClientService() {
    return clientService;
  }

  public void setClientService(ClientService clientService) {
    this.clientService = clientService;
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
    resetEntity();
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

  public LazyDataModel<Client> getLazyDataModel() {
    if (lazyDataModel == null && clientService != null) {
      lazyDataModel = new LazyDataModel<Client>() {
        @Override
        public List<Client> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          List<Client> result = clientService.getAllByCriteria(new MyCriteria(first, pageSize, sortField, sortOrder, filters));
          lazyDataModel.setRowCount(result.size());
          return result;
        }
      };
    }
    return lazyDataModel;
  }

  public void setLazyDataModel(LazyDataModel<Client> lazyDataModel) {
    this.lazyDataModel = lazyDataModel;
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
