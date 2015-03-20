package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.criteria.ClientCriteria;
import ru.iozee.common.view.PFSortOrderConverter;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 20.11.2014
 */
@Named
@ViewScoped
public class ClientSearchMB implements Serializable {

  private ClientService clientService;

  private LazyDataModel<Client> lazyDataModel;

  private String name;

  private String mobileFirst;

  private String phoneFirst;

  private String email;

  private Integer ordersCountFrom;

  private Integer ordersCountTo;

  @PostConstruct
  public void init() {
    clientService = MyBeansFactory.getInstance().getClientService();
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getMobileFirst() {
    return mobileFirst;
  }

  public void setMobileFirst(String mobileFirst) {
    this.mobileFirst = mobileFirst;
  }

  public String getPhoneFirst() {
    return phoneFirst;
  }

  public void setPhoneFirst(String phoneFirst) {
    this.phoneFirst = phoneFirst;
  }

  public Integer getOrdersCountFrom() {
    return ordersCountFrom;
  }

  public void setOrdersCountFrom(Integer ordersCountFrom) {
    this.ordersCountFrom = ordersCountFrom;
  }

  public void setOrdersCountTo(Integer ordersCountTo) {
    this.ordersCountTo = ordersCountTo;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public Integer getOrdersCountTo() {
    return ordersCountTo;
  }

  public LazyDataModel<Client> getLazyDataModel() {
    if (lazyDataModel == null) {
      initDataModel();
    }
    return lazyDataModel;
  }

  private void initDataModel() {
    lazyDataModel = new LazyDataModel<Client>() {
      @Override
      public List<Client> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        ClientCriteria myCriteria = new ClientCriteria(first, pageSize, sortField, PFSortOrderConverter.getMySortOrder(sortOrder), filters);
        List<Client> result = clientService.getAllByCriteria(myCriteria);
        lazyDataModel.setRowCount(clientService.getObjectsCount(myCriteria));
        return result;
      }
    };
  }

  public void search() {
    lazyDataModel = new LazyDataModel<Client>() {
      @Override
      public List<Client> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        ClientCriteria criteria = new ClientCriteria(first, pageSize, sortField, PFSortOrderConverter.getMySortOrder(sortOrder), filters);

        if (!Strings.isNullOrEmpty(name)) {
          criteria.addNameCondition(name);
        }

        if (!Strings.isNullOrEmpty(mobileFirst)) {
          criteria.addMobileFirstCondition(mobileFirst);
        }

        if (!Strings.isNullOrEmpty(phoneFirst)) {
          criteria.addPhoneFirstCondition(phoneFirst);
        }

        if (!Strings.isNullOrEmpty(email)) {
          criteria.addEmailCondition(email);
        }

        if (ordersCountFrom != null && ordersCountTo != null) {
          criteria.addOrdersCountBetweenCondition(ordersCountFrom, ordersCountTo);
        } else {
          if (ordersCountFrom != null) {
            criteria.addOrdersCountFromCondition(ordersCountFrom);
          }
          if (ordersCountTo != null) {
            criteria.addOrdersCountToCondition(ordersCountTo);
          }
        }

        List<Client> result = clientService.getAllByCriteria(criteria);
        lazyDataModel.setRowCount(clientService.getObjectsCount(criteria));
        return result;
      }
    };
  }

  /**
   * Reset search criteria
   */
  public void resetSearch() {
    if (isSearchOn()) {
      initDataModel();
      name = null;
      mobileFirst = null;
      phoneFirst = null;
      email = null;
      ordersCountFrom = null;
      ordersCountTo = null;
    }
  }

  private boolean isSearchOn() {
    return !Strings.isNullOrEmpty(name) ||
        !Strings.isNullOrEmpty(mobileFirst) ||
        !Strings.isNullOrEmpty(phoneFirst) ||
        !Strings.isNullOrEmpty(email) ||
        ordersCountFrom != null ||
        ordersCountTo != null;
  }
}
