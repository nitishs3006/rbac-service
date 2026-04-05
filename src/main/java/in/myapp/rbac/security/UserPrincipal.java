package in.myapp.rbac.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import in.myapp.rbac.entity.User;

public class UserPrincipal implements UserDetails {
	
	private static final long serialVersionUID = 1L;
	private User user;

	public UserPrincipal(User user) {
		super();
		this.user = user;
	}
	
	public Long getId() {
		System.out.println("NS DEBUG -> USERMANAGEMENTCONTROLLER ---------------------4");
		System.out.println(user.getId());
		return user.getId();
	}
	
	public String getRole() {
		return user.getRole().name();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(new SimpleGrantedAuthority("ROLE_"+user.getRole().name()));
	}

	@Override
	public String getPassword() {
		return user.getPassword();
	}

	@Override
	public String getUsername() {
		return user.getUsername();
	}
	
	
	
}
