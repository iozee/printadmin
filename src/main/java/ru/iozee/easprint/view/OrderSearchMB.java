package ru.iozee.easprint.view;

import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderSearchBean;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@Named
@ViewScoped
public class OrderSearchMB implements Serializable {

  private OrderService orderService;

  private LazyDataModel<Order> lazyDataModel;

  private OrderSearchBean orderSearchBean;

  @PostConstruct
  public void init() {
    orderService = MyBeansFactory.getInstance().getOrderService();
    orderSearchBean = new OrderSearchBean();
    initDataModel();
  }

  public LazyDataModel<Order> getLazyDataModel() {
    return lazyDataModel;
  }

  private void initDataModel() {
    lazyDataModel = new LazyDataModel<Order>() {
      @Override
      public Order getRowData(String rowKey) {
        return orderService.getById(Integer.valueOf(rowKey));
      }

      @Override
      public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
        List<Order> result = orderService.getAllByCriteria(orderSearchBean);
        lazyDataModel.setRowCount(0);
        return result;
      }
    };
  }

  public OrderSearchBean getOrderSearchBean() {
    return orderSearchBean;
  }

  public String convertDate(Date date) {
    return new SimpleDateFormat("dd.MM.yyyy").format(date);
  }

  public boolean containsService(ServiceEnum serviceEnum) {
    return orderSearchBean.containsService(serviceEnum);
  }

  public void removeService(ServiceEnum serviceEnum) {
    orderSearchBean.removeService(serviceEnum);
  }
}
