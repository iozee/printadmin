package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.primefaces.event.SelectEvent;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.criteria.IClientCriteria;
import ru.iozee.common.criteria.QClientCriteria;
import ru.iozee.common.criteria.QOrderCriteria;
import ru.iozee.common.criteria.hibernate.ClientHibernateCriteria;
import ru.iozee.common.criteria.QCommonCriteria;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.PFSortOrderConverter;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
    initDataModel();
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
    return lazyDataModel;
  }

  private void initDataModel() {
    lazyDataModel = new LazyDataModel<Client>() {

      @Override
      public Client getRowData(String rowKey) {
        return clientService.getById(Integer.valueOf(rowKey));
      }

      @Override
      public List<Client> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {

        QClientCriteria criteria = new QClientCriteria(first, pageSize, sortField, PFSortOrderConverter.getMySortOrder(sortOrder), filters);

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

        List<Client> result = criteria.getAll();
        lazyDataModel.setRowCount(criteria.getCount());
        return result;
      }
    };
  }

  public List<Client> completeClientByPhone(String phone) {
    QClientCriteria qClientCriteria = new QClientCriteria();
    qClientCriteria.setLimit(10);
    if (!Strings.isNullOrEmpty(phone)) {
      qClientCriteria.addMobileFirstCondition(phone);
    }
    return qClientCriteria.getAll();
  }

  public List<Client> completeClientByName(String name) {
    QClientCriteria qClientCriteria = new QClientCriteria();
    qClientCriteria.setLimit(10);
    if (!Strings.isNullOrEmpty(name)) {
      qClientCriteria.addNameCondition(name);
    }
    return qClientCriteria.getAll();
  }

  /**
   * Reset search criteria
   */
  public void resetSearch() {
    name = null;
    mobileFirst = null;
    phoneFirst = null;
    email = null;
    ordersCountFrom = null;
    ordersCountTo = null;
  }

  public void onClientSelect(SelectEvent event) {
    ViewUtils.showMessage(event.getObject().toString());
  }
}
