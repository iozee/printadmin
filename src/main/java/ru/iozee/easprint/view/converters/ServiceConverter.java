package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.view.ServiceMB;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@FacesConverter(value = "serviceConverter")
public class ServiceConverter extends AbstractConverter {
  @Override
  public Object getAsObject(FacesContext facesContext, UIComponent uiComponent, String s) {
    if (s == null || s.equals("")) {
      return null;
    }
    ServiceMB serviceMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{serviceMB}", ServiceMB.class);
    return serviceMB.getServiceByName(s);
  }
}
