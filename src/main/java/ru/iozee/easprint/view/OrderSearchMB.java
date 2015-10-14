package ru.iozee.easprint.view;

import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.view.PFSortOrderConverter;
import ru.iozee.easprint.enums.ServiceEnum;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.service.OrderCriteria;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.view.ViewScoped;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

@ManagedBean
@ViewScoped
public class OrderSearchMB implements Serializable {

  private OrderService orderService;

  private LazyDataModel<Order> lazyDataModel;

  private OrderCriteria orderCriteria;

  @PostConstruct
  private void init() {
    orderService = MyBeansFactory.getInstance().getOrderService();
    orderCriteria = new OrderCriteria();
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
        orderCriteria = OrderCriteria
            .builder()
            .limit(5)
            .offset(first)
            .sortField(sortField)
            .sortOrder(PFSortOrderConverter.getMySortOrder(sortOrder))
            .build();
        List<Order> result = orderService.getAllByCriteria(orderCriteria);
        lazyDataModel.setRowCount(orderService.getCountByCriteria(orderCriteria));
        return result;
      }
    };
  }

  public OrderCriteria getOrderCriteria() {
    return orderCriteria;
  }

  public String convertDate(Date date) {
    return new SimpleDateFormat("dd.MM.yyyy").format(date);
  }

  public boolean containsService(ServiceEnum serviceEnum) {
    return orderCriteria.containsService(serviceEnum);
  }

  public void removeService(ServiceEnum serviceEnum) {
    orderCriteria.removeService(serviceEnum);
  }
}
