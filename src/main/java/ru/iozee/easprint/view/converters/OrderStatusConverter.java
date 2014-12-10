package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.OrderService;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@ManagedBean
@ViewScoped
public class OrderStatusConverter extends AbstractConverter {

  @ManagedProperty(value = "#{orderService}")
  private OrderService orderService;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return orderService.getStatusById(Integer.parseInt(submittedValue));
  }

  public OrderService getOrderService() {
    return orderService;
  }

  public void setOrderService(OrderService orderService) {
    this.orderService = orderService;
  }
}
