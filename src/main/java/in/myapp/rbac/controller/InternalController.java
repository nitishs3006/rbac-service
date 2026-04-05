package in.myapp.rbac.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.myapp.rbac.dto.TokenValidationResponse;
import in.myapp.rbac.security.JwtService;


@RestController
@RequestMapping("/api/internal")
public class InternalController {
	
	private final JwtService jwtService;

    public InternalController(JwtService jwtService) {
		super();
		this.jwtService = jwtService;
	}

	@PostMapping("/validate")
    public ResponseEntity<TokenValidationResponse> validateToken(
            @RequestHeader("Authorization") String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
        	return ResponseEntity.ok(new TokenValidationResponse(false, "Missing or malformed Authorization header"));
        }

        String token = authHeader.substring(7);
        try {
            if (jwtService.isTokenExpired(token)) {
                return ResponseEntity.ok(new TokenValidationResponse(false, "Token expired"));
            }
            String username = jwtService.extractUsername(token);
            Long userId   = jwtService.extractUserId(token);
            String role     = jwtService.extractRole(token);

            if (!jwtService.isTokenValid(token, username)) {
            	return ResponseEntity.ok(new TokenValidationResponse(false, "Token Invalid"));
            }
            
            return ResponseEntity.ok(new TokenValidationResponse(true,userId,username,role,"Success"));

        } catch (Exception e) {
        	return ResponseEntity.ok(new TokenValidationResponse(false, "Parse error: " + e.getMessage()));

        }
    }

}
