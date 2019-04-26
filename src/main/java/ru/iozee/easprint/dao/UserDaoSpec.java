package ru.iozee.easprint.dao;

import org.springframework.security.core.GrantedAuthority;
import ru.iozee.easprint.model.User;

import java.util.Set;

public interface UserDaoSpec {

    Set<GrantedAuthority> getUserAuthorities(User user);

}

