package ru.iozee.easprint.view;

import ru.iozee.common.view.AbstractConverter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@FacesConverter(value = "serviceUnitConverter")
public class ServiceUnitConverter extends AbstractConverter {
  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    ServiceMB serviceMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{serviceMB}", ServiceMB.class);
    return serviceMB.getServiceUnitByName(submittedValue);
  }
}
