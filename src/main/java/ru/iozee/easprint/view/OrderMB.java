package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.primefaces.context.RequestContext;
import org.primefaces.extensions.model.timeline.TimelineEvent;
import org.primefaces.extensions.model.timeline.TimelineModel;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.EAPrintConsts;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.model.OrderStatus;
import ru.iozee.easprint.service.OrderService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderMB {

  @Resource
  private OrderService orderService;

  private LazyDataModel<Order> lazyDataModel;

  private TimelineModel allOrdersTimeline;

  private TimelineModel clientOrdersTimeline;

  private int orderWizardStep;

  public LazyDataModel<Order> getLazyDataModel() {
    if (lazyDataModel == null && orderService != null) {
      lazyDataModel = new LazyDataModel<Order>() {
        @Override
        public List<Order> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          List<Order> result = orderService.getAllByCriteria(new DataGridSortWrapper(first, pageSize, sortField, sortOrder, filters, Order.class));
          lazyDataModel.setRowCount(orderService.getAllCount());
          return result;
        }
      };
    }
    return lazyDataModel;
  }

  public void setLazyDataModel(LazyDataModel<Order> lazyDataModel) {
    this.lazyDataModel = lazyDataModel;
  }

  public TimelineModel getAllOrdersTimeline() {
    if (allOrdersTimeline == null) {
      allOrdersTimeline = new TimelineModel();
      for (Order order : orderService.getAll()) {
        allOrdersTimeline.add(new TimelineEvent(order.getOrderId(), order.getTimeCreated()));
      }
    }
    return allOrdersTimeline;
  }

  public TimelineModel getClientOrdersTimeline() {
    if (clientOrdersTimeline == null) {
      clientOrdersTimeline = new TimelineModel();
      for (Order order : orderService.getAll()) {
        clientOrdersTimeline.add(new TimelineEvent(order.getClient().getName(), order.getTimeCreated()));
      }
    }
    return clientOrdersTimeline;
  }

  public List<Order> getOrdersByClient(Client client) {
    return orderService.getOrdersByClient(client);
  }

  public List<OrderStatus> getAllOrderStatuses() {
    return orderService.getAllStatuses();
  }

  public OrderStatus getOrderStatusByName(String s) {
    return orderService.getStatusByName(s);
  }

  public void showOrderDialog() {
    String orderId = FacesContext.getCurrentInstance().getExternalContext().getRequestParameterMap().get("orderId");
    if (!Strings.isNullOrEmpty(orderId)) {
      Order linkedOrder = orderService.getOrderById(Integer.valueOf(orderId));
      if (linkedOrder != null) {
        RequestContext.getCurrentInstance().update(":orderForm:orderDialog");
        RequestContext.getCurrentInstance().execute("PF('orderDialog').show();");
      } else {
        ViewUtils.showMessage("Заказ не найден по ссылке");
      }
    }
  }

  public int getAllOrdersCount() {
    return orderService.getAllCount();
  }

  public int getNewOrdersCount() {
    return orderService.getOrdersCountByCode(EAPrintConsts.OrderStatusCode.NEW);
  }

  public int getInWorkOrdersCount() {
    return orderService.getOrdersCountByCode(EAPrintConsts.OrderStatusCode.IN_WORK);
  }

  public int getCompleteOrdersCount() {
    return orderService.getOrdersCountByCode(EAPrintConsts.OrderStatusCode.COMPLETE);
  }

  public int getOrderWizardStep() {
    return orderWizardStep;
  }

  public void setOrderWizardStep(int orderWizardStep) {
    this.orderWizardStep = orderWizardStep;
  }

  public void loadWorksWizardStep() {
    orderWizardStep++;
  }

  public void prevWizardStep() {
    orderWizardStep--;
  }
}