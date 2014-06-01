package ru.iozee.easprint.mb;

import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@ManagedBean
@ViewScoped
@Component
public class ClientMB {

  private Client client;

  @Resource
  private ClientService clientService;

  private LazyDataModel<Client> lazyDataModel;

  public ClientService getClientService() {
    return clientService;
  }

  public void setClientService(ClientService clientService) {
    this.clientService = clientService;
  }

  public void setClient(Client client) {
    this.client = client;
  }

  public Client getClient() {
    if (client == null) {
      resetEntity();
    }
    return client;
  }

  public void createClient() {
    if (client == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    clientService.create(client);
    resetEntity();
    RequestContext.getCurrentInstance().execute("PF('addClientDialog').hide();");
    ViewUtils.showMessage("Клиент внесен в базу данных");
  }

  public void updateClient() {
    if (client == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    clientService.update(client);
    ViewUtils.showMessage("Изменения сохранены");
  }

  public void resetEntity() {
    client = new Client();
  }

  public LazyDataModel<Client> getLazyDataModel() {
    if (lazyDataModel == null && clientService != null) {
      lazyDataModel = new LazyDataModel<Client>() {
        @Override
        public List<Client> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          List<Client> result = clientService.getAllByCriteria(first, pageSize, sortField, PFSortOrderConverter.getSortOrder(sortOrder), filters);
          lazyDataModel.setRowCount(clientService.getClientsCount());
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
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    clientService.delete(client);
    ViewUtils.showMessage("Запись удалена");
  }
}
