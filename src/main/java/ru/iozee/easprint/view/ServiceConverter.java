package ru.iozee.easprint.view;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.Resource;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@FacesConverter(value = "serviceConverter")
public class ServiceConverter extends AbstractConverter {
  private ServiceService service;

  @Resource
  public void setService(ServiceService service) {
    this.service = service;
  }

  public ServiceService getService() {
    return service;
  }

  @Override
  public Object getAsObject(FacesContext facesContext, UIComponent uiComponent, String s) {
    if (s == null || s.equals("")) {
      return null;
    }
    ServiceMB serviceMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{serviceMB}", ServiceMB.class);
    return serviceMB.getServiceByName(s);
  }
}
