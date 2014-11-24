package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.criteria.MyCriteria;
import ru.iozee.common.criteria.SQLOperator;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 20.11.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderSearchMB {

  @Resource
  private OrderService orderService;

  private LazyDataModel<Order> lazyDataModel;

  private String orderId;

  private Date startDate;

  private Date endDate;

  private Client client;

  public String getOrderId() {
    return orderId;
  }

  public void setOrderId(String orderId) {
    this.orderId = orderId;
  }

  public Client getClient() {
    return client;
  }

  public void setClient(Client client) {
    this.client = client;
  }

  public Date getStartDate() {
    return startDate;
  }

  public void setStartDate(Date startDate) {
    this.startDate = startDate;
  }

  public Date getEndDate() {
    return endDate;
  }

  public void setEndDate(Date endDate) {
    this.endDate = endDate;
  }

  public LazyDataModel<Order> getLazyDataModel() {
    if (lazyDataModel == null && orderService != null) {
      initDataModel();
    }
    return lazyDataModel;
  }

  private void initDataModel() {
    lazyDataModel = new LazyDataModel<Order>() {
      @Override
      public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        List<Order> result = orderService.getAllByCriteria(new MyCriteria(first, pageSize, sortField, sortOrder, filters, Order.class));
        lazyDataModel.setRowCount(orderService.getAllCount());
        return result;
      }
    };
  }

  public void search() {
    lazyDataModel = new LazyDataModel<Order>() {
      @Override
      public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        MyCriteria criteria = new MyCriteria(first, pageSize, sortField, sortOrder, filters, Order.class);
        if (!Strings.isNullOrEmpty(orderId)) {
          criteria.addCondition("orderId", orderId);
        }
        if (client != null) {
          criteria.addCondition("client", client);
        }
        if (startDate != null && endDate != null) {
          criteria.addCondition("dateCreated", SQLOperator.BETWEEN, startDate, endDate);
        }
        List<Order> result = orderService.getAllByCriteria(criteria);
        lazyDataModel.setRowCount(orderService.getAllCount());
        return result;
      }
    };
  }

  /**
   * Reset search criteria
   */
  public void resetSearch() {
    initDataModel();
    orderId = null;
    client = null;
    startDate = null;
    endDate = null;
  }

  public boolean isSearchOn() {
    return !Strings.isNullOrEmpty(orderId) || client != null;
  }
}
