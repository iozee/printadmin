package ru.iozee.easprint.security;

import ru.iozee.common.security.RolesEnum;
import ru.iozee.common.security.SecurityUtils;
import ru.iozee.easprint.model.OrderItemStatusLink;

import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;

/**
 * @author izerenev
 *         Date: 14.12.2014
 */
@Named
@ViewScoped
public class OrderSecurityMB implements Serializable {

  public boolean isTransitionElegible(OrderItemStatusLink statusTransition) {
    return SecurityUtils.isSA() || SecurityUtils.hasAnyRole(RolesEnum.toRoleSet(statusTransition.getRoles()));
  }

}
