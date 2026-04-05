package in.myapp.rbac.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import in.myapp.rbac.dto.AuthDTO.AuthResponse;
import in.myapp.rbac.dto.AuthDTO.LoginRequest;
import in.myapp.rbac.dto.AuthDTO.RefreshTokenRequest;
import in.myapp.rbac.entity.User;
import in.myapp.rbac.repository.UserRepository;
import in.myapp.rbac.security.JwtService;
import in.myapp.rbac.security.UserPrincipal;

@Service
public class AuthService {
	
	private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    
    @Autowired
	public AuthService(AuthenticationManager authenticationManager, UserRepository userRepository,
			JwtService jwtService) {
		super();
		this.authenticationManager = authenticationManager;
		this.userRepository = userRepository;
		this.jwtService = jwtService;
	}
    
    public AuthResponse login(LoginRequest request) {
    	Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
    			request.getUsername(), request.getPassword()));
    	UserPrincipal principal = (UserPrincipal) auth.getPrincipal();
    	User user = userRepository.findByUsername(principal.getUsername()).orElseThrow();
    	System.out.println(user.getUsername());
    	String accessToken = jwtService.generateToken(user);
    	String refreshToken = jwtService.generateRefreshToken(user);
    	return new AuthResponse(accessToken, refreshToken, "Bearer", user.getId(), user.getUsername(), user.getRole().name());
    }
    
    public AuthResponse refresh(RefreshTokenRequest request) {
        String username = jwtService.extractUsername(request.getRefreshToken());
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!jwtService.isTokenValid(request.getRefreshToken(), username)) {
            throw new RuntimeException("Invalid or expired refresh token");
        }

        return new AuthResponse(
                jwtService.generateToken(user),
                jwtService.generateRefreshToken(user),"Bearer",
                user.getId(), user.getUsername(), user.getRole().name());
    }

}
