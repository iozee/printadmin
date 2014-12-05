package ru.iozee.common.security;

/**
 * @author izerenev
 *         Date: 04.12.2014
 */
public enum SPELSecurityExpressions {

  ;

  public static final String IS_AUTHENTICATED = "isAuthenticated()";

  public static final String MANAGER = "hasAnyRole('ROLE_SA, ROLE_MANAGER')";

}
