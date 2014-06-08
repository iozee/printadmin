package ru.iozee.easprint.view;

import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.ClientService;

import javax.annotation.Resource;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.FacesConverter;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@FacesConverter(value = "clientConverter")
public class ClientConverter extends AbstractConverter {
  private ClientService service;

  @Resource
  public void setService(ClientService service) {
    this.service = service;
  }

  public ClientService getService() {
    return service;
  }

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    ClientMB clientMB = facesContext.getApplication().evaluateExpressionGet(facesContext, "#{clientMB}", ClientMB.class);
    return clientMB.getClientByName(submittedValue);
  }
}
