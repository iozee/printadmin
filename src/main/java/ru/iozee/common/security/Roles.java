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

  /*
  These constants are used only where enums can not be used (e.g. as annotation values)
   */

  public static final String ANONYMOUS = "ROLE_ANONYMOUS";

  public static final String SA = "ROLE_SA";

  public static final String MANAGER = "ROLE_MANAGER";

  public static final String PREPRESS = "PREPRESS";

  public static final String PRESS = "PRESS";

  public static final String POSTPRESS = "POSTPRESS";

  public static List<String> getAuthorizedRoles() {
    return new ArrayList<String>(5) {{
      add(ROLE_SA.toString());
      add(ROLE_MANAGER.toString());
      add(ROLE_PREPRESS.toString());
      add(ROLE_PRESS.toString());
      add(ROLE_POSTPRESS.toString());
    }};
  }

  @Override
  public String toString() {
    return name();
  }
}
