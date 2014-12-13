package ru.iozee.easprint.view.converters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.ServiceService;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@Component
@Scope(value = "session")
public class ServiceMaterialConverter extends AbstractConverter {

  @Qualifier("serviceService")
  @Autowired
  private ServiceService service;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return service.getMaterialById(Integer.parseInt(submittedValue));
  }
}
