package ru.iozee.easprint.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;

import java.util.Collection;

/**
 * Class representing User entity
 */
public class UserData extends User {

    private final ru.iozee.easprint.model.User user;

    public UserData(ru.iozee.easprint.model.User user, boolean accountNonExpired, boolean credentialsNonExpired, boolean accountNonLocked, Collection<? extends GrantedAuthority> authorities) {
        super(user.getName(), user.getPassword(), user.isEnabled(), accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
        this.user = user;
    }

    public ru.iozee.easprint.model.User getUser() {
        return user;
    }
}
