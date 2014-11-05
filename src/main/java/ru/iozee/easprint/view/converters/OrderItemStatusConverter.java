package ru.iozee.easprint.view.converters;

import org.springframework.stereotype.Component;
import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.OrderItemService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@ManagedBean
@ViewScoped
@Component
public class OrderItemStatusConverter extends AbstractConverter {

  @Resource
  private OrderItemService orderItemService;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return orderItemService.getItemStatusById(Integer.parseInt(submittedValue));
  }
}
