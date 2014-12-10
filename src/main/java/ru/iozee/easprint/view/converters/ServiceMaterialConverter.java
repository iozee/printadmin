package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.ServiceService;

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
public class ServiceMaterialConverter extends AbstractConverter {

  @ManagedProperty(value = "#{serviceService}")
  private ServiceService service;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return service.getMaterialById(Integer.parseInt(submittedValue));
  }

  public ServiceService getService() {
    return service;
  }

  public void setService(ServiceService service) {
    this.service = service;
  }
}
