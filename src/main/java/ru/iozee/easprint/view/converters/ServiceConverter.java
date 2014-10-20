package ru.iozee.easprint.view.converters;

import org.springframework.stereotype.Component;
import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

/**
 * @author izerenev
 *         Date: 05.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class ServiceConverter extends AbstractConverter {

  @Resource
  private ServiceService service;

  @Override
  public Object getAsObject(FacesContext facesContext, UIComponent uiComponent, String s) {
    if (s == null || s.equals("")) {
      return null;
    }
    return service.getById(Integer.parseInt(s));
  }
}
