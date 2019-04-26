package ru.iozee.easprint.view.converters;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.iozee.common.view.AbstractConverter;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.service.OrderService;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;

@Component
public class MaterialConverter extends AbstractConverter {

    @Autowired
    private OrderService orderService;

    public Object getAsObject(FacesContext facesContext, UIComponent component, String submittedValue) {
        if (submittedValue == null || submittedValue.equals("")) {
            return null;
        }
        return orderService.getEntityById(Integer.parseInt(submittedValue), Material.class);
    }
}
