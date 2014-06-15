package ru.iozee.easprint.view;

import ru.iozee.common.view.AbstractConverter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@FacesConverter(value = "orderItemStatusConverter")
public class OrderItemStatusConverter extends AbstractConverter {
  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    OrderMB orderMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{orderMB}", OrderMB.class);
    return orderMB.getOrderItemStatusByName(submittedValue);
  }
}
