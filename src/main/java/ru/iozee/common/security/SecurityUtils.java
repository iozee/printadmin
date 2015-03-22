package ru.iozee.common.security;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import ru.iozee.common.model.User;
import ru.iozee.common.service.UserData;

import javax.servlet.http.HttpServletRequest;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 27.11.2014
 */
public class SecurityUtils {

  public static User getCurrentUser() {
    return ((UserData) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
  }

  /*
   * Used in custom security taglib
   */
  public static boolean isManager() {
    return isCurrentUserInRole(RolesEnum.ROLE_MANAGER);
  }

  /*
   * Used in custom security taglib
   */
  public static boolean isPrePress() {
    return isCurrentUserInRole(RolesEnum.ROLE_PREPRESS);
  }

  /*
   * Used in custom security taglib
   */
  public static boolean isSA() {
    return isCurrentUserInRole(RolesEnum.ROLE_SA);
  }

  /*
   * Used in custom security taglib
   */
  public static boolean isLoggedIn() {
    return isRolesIntersect(getUserRoles(), RolesEnum.getAuthorizedRoles());
  }

  public static boolean hasAnyRole(Collection<RolesEnum> roles) {
    return isRolesIntersect(roles, getUserRoles());
  }

  private static Set<RolesEnum> getUserRoles() {
    SecurityContext context = SecurityContextHolder.getContext();
    if (context == null) {
      return Collections.emptySet();
    }
    Authentication authentication = context.getAuthentication();
    if (authentication == null) {
      return Collections.emptySet();
    }
    Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
    if (authorities == null || authorities.isEmpty()) {
      return Collections.emptySet();
    }
    Set<RolesEnum> roles = new HashSet<RolesEnum>(authorities.size());
    for (GrantedAuthority authority : authorities) {
      roles.add(RolesEnum.valueOf(authority.getAuthority()));
    }
    return Collections.unmodifiableSet(roles);
  }

  private static boolean isCurrentUserInRole(RolesEnum role) {
    HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
    return request.isUserInRole(applyRole(role));
  }

  private static String applyRole(RolesEnum role) {
    if (role == RolesEnum.ROLE_SA) {
      return RolesEnum.ROLE_SA.toString();
    }
    return RolesEnum.ROLE_SA + "," + role;
  }

  private static boolean isRolesIntersect(Collection<RolesEnum> firstSet, Collection<RolesEnum> secondSet) {
    Collection<RolesEnum> smallerSet;
    Collection<RolesEnum> largerSet;
    if (firstSet.size() <= secondSet.size()) {
      smallerSet = firstSet;
      largerSet = secondSet;
    } else {
      smallerSet = secondSet;
      largerSet = firstSet;
    }
    for (RolesEnum value : largerSet) {
      if (smallerSet.contains(value)) {
        return true;
      }
    }
    return false;
  }
}
