package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.OrderItemService;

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
public class OrderItemStatusConverter extends AbstractConverter {

  @ManagedProperty(value = "#{orderItemService}")
  private OrderItemService orderItemService;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return orderItemService.getItemStatusById(Integer.parseInt(submittedValue));
  }

  public OrderItemService getOrderItemService() {
    return orderItemService;
  }

  public void setOrderItemService(OrderItemService orderItemService) {
    this.orderItemService = orderItemService;
  }
}
