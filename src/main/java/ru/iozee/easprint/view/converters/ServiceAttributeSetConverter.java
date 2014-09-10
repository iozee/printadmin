package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.view.ServiceMB;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@FacesConverter(value = "serviceAttributeSetConverter")
public class ServiceAttributeSetConverter extends AbstractConverter {
  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    ServiceMB serviceMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{serviceMB}", ServiceMB.class);
    return serviceMB.getAttributeSetByName(submittedValue);
  }
}
