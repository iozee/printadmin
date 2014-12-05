package ru.iozee.common.security;

import org.springframework.faces.security.FaceletsAuthorizeTag;

/**
 * @author izerenev
 *         Date: 27.11.2014
 */
@SuppressWarnings("WeakerAccess")
public class SecurityUtils {

  public static boolean isManager() {
    return isCurrentUserInRole(Roles.ROLE_MANAGER);
  }

  public static boolean isPrePress() {
    return isCurrentUserInRole(Roles.ROLE_PREPRESS);
  }

  public static boolean isSA() {
    return isCurrentUserInRole(Roles.ROLE_SA);
  }

  public static boolean isAuthorized() {
    FaceletsAuthorizeTag authorizeTag = new FaceletsAuthorizeTag();
    authorizeTag.setIfAnyGranted(Roles.ROLE_SA + "," +
        Roles.ROLE_MANAGER + "," +
        Roles.ROLE_PREPRESS + "," +
        Roles.ROLE_PRESS + "," +
        Roles.ROLE_POSTPRESS);
    return authorizeTag.authorizeUsingGrantedAuthorities();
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
