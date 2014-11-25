package ru.iozee.common.security;

import java.util.ArrayList;
import java.util.List;

/**
 * @author izerenev
 *         Date: 21.03.2014
 */
public enum Roles {

  ROLE_ANONYMOUS,

  ROLE_SA,

  ROLE_MANAGER,

  ROLE_PREPRESS,

  ROLE_PRESS,

  ROLE_POSTPRESS;

  public static List<String> getAuthorizedRoles() {
    return new ArrayList<String>(5) {{
      add(ROLE_SA.toString());
      add(ROLE_MANAGER.toString());
      add(ROLE_PREPRESS.toString());
      add(ROLE_PRESS.toString());
      add(ROLE_POSTPRESS.toString());
    }};
  }
}
