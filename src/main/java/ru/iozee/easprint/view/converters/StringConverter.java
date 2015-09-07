package ru.iozee.easprint.view.converters;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import ru.iozee.common.view.AbstractConverter;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

/**
 * @author izerenev
 *         Date: 18.03.2014
 */
@Component
@Scope(value = "session")
public class StringConverter extends AbstractConverter {

  public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
    if (submittedValue == null || submittedValue.equals("")) {
      return null;
    }
    return submittedValue;
  }

}
