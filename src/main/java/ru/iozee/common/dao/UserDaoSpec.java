package ru.iozee.common.dao;

import org.springframework.security.core.GrantedAuthority;
import ru.iozee.common.model.User;

import java.util.Set;

public interface UserDaoSpec {

  Set<GrantedAuthority> getUserAuthorities(User user);

}

