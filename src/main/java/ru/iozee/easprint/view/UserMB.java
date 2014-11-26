package ru.iozee.easprint.view;

import com.google.common.collect.Sets;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.common.service.UserService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 25.11.2014
 */
@ManagedBean
@ViewScoped
@Component
public class UserMB {

  @Qualifier("printUserServiceImpl")
  @Resource
  private UserService userService;

  public boolean hasAnyRole(String rolesCommaSeparated) {
    rolesCommaSeparated = rolesCommaSeparated.replace(" ", "");
    Set<String> existingRolesSet = getRoles();
    Set<String> rolesToFind = Sets.newHashSet(rolesCommaSeparated.split(","));
    if (existingRolesSet.size() <= rolesToFind.size()) {
      return isSetsIntersect(existingRolesSet, rolesToFind);
    } else {
      return isSetsIntersect(rolesToFind, existingRolesSet);
    }
  }

  private Set<String> getRoles() {
    return userService.getRoles();
  }

  private boolean isSetsIntersect(Set<String> smallerSet, Set<String> largerSet) {
    for (String value : smallerSet) {
      if (largerSet.contains(value)) {
        return true;
      }
    }
    return false;
  }
}
