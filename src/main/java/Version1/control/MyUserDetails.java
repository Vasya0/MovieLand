package Version1.control;

import Version1.Entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

public class MyUserDetails implements UserDetails {

    private final User user;

    public MyUserDetails(User user) {
        this.user = user;
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return Collections.singletonList(new SimpleGrantedAuthority(user.getRole()));
    }


    @Override
    public String getPassword() {
        return user.getPassword();
    }


    @Override
    public String getUsername() {
        return user.getUsername();
    }


    @Override
    public boolean isAccountNonExpired() {
        return true; // true = аккаунт не просрочен
    }

    @Override
    public boolean isAccountNonLocked() {
        return true; // true = аккаунт не заблокирован
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true; // true = пароль не просрочен
    }

    @Override
    public boolean isEnabled() {
        return true; // true = аккаунт активен
    }
}