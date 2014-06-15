package ru.iozee.easprint.view;

import ru.iozee.common.view.AbstractConverter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@FacesConverter(value = "clientConverter")
public class ClientConverter extends AbstractConverter {
  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    ClientMB clientMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{clientMB}", ClientMB.class);
    return clientMB.getClientByName(submittedValue);
  }
}
