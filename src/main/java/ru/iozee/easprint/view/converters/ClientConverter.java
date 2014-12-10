package ru.iozee.easprint.view.converters;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.ClientService;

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
public class ClientConverter extends AbstractConverter {

  @ManagedProperty(value = "#{clientService}")
  private ClientService service;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return service.getById(Integer.parseInt(submittedValue));
  }

  public ClientService getService() {
    return service;
  }

  public void setService(ClientService service) {
    this.service = service;
  }
}
