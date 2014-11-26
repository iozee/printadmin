package ru.iozee.common.security;

import org.springframework.faces.security.FaceletsAuthorizeTag;

/**
 * @author izerenev
 *         Date: 27.11.2014
 */
public class SecurityUtils {

  public static boolean isManager() {
    return isCurrentUserInRole(Roles.ROLE_MANAGER);
  }

  public static boolean isSA() {
    return isCurrentUserInRole(Roles.ROLE_SA);
  }

  private static boolean isCurrentUserInRole(Roles role) {
    FaceletsAuthorizeTag authorizeTag = new FaceletsAuthorizeTag();
    authorizeTag.setIfAnyGranted(applyRole(role));
    return authorizeTag.authorizeUsingGrantedAuthorities();
  }

  private static String applyRole(Roles role) {
    if (role == Roles.ROLE_SA) {
      return Roles.ROLE_SA.toString();
    }
    return Roles.ROLE_SA + "," + role;
  }

}
