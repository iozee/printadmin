package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.view.OrderCreationMB;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@FacesConverter(value = "materialConverter")
public class MaterialConverter extends AbstractConverter {
  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    OrderCreationMB orderCreationMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{orderCreationMB}", OrderCreationMB.class);
    return orderCreationMB.getMaterialByName(submittedValue);
  }
}
