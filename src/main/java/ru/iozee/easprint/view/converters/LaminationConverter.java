package ru.iozee.easprint.view.converters;

import com.google.common.base.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.model.Lamination;
import ru.iozee.easprint.service.OrderService;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@Component
@Scope(value = "session")
public class LaminationConverter extends AbstractConverter {

  @Qualifier("orderService")
  @Autowired
  private OrderService service;

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (Strings.isNullOrEmpty(submittedValue)) {
      return null;
    }
    return service.getEntityById(Integer.parseInt(submittedValue), Lamination.class);
  }
}
