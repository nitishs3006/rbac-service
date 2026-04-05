package in.myapp.rbac.security;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import in.myapp.rbac.entity.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secret}")
	private String secretKey;
	
	@Value("${jwt.expiration}")
	private Long jwtExpiration;
	
	@Value("${jwt.refresh-expiration}")
	private Long refreshExpiration;
	

	private Key getSigningKey() {
		byte[] ketBytes = Decoders.BASE64.decode(secretKey);
		return Keys.hmacShaKeyFor(ketBytes);
	}
	
	private String buildToken(Map<String, Object> extraClaims, String subject, Long expiration) {
		
		return Jwts.builder()
		        .setClaims(extraClaims)
		        .setSubject(subject)
		        .setIssuedAt(new Date(System.currentTimeMillis()))
		        .setExpiration(new Date(System.currentTimeMillis() + expiration)) 
		        .signWith(getSigningKey(), SignatureAlgorithm.HS256)
		        .compact();
	}
	
	public String generateToken(User user) {
		Map<String, Object> claims = new HashMap<>();
		claims.put("role", user.getRole());
		claims.put("userId", user.getId());
		System.out.println("NS---> JWTSERVICE: JWTEXPIRATION: "+jwtExpiration);
		return buildToken(claims,user.getUsername(),jwtExpiration);
	}
	
	public String generateRefreshToken(User user) {
		return buildToken(new HashMap<>(), user.getUsername(),refreshExpiration);
	}
	
	private Claims extractAllClaims(String token) {
		return Jwts.parserBuilder().setSigningKey(getSigningKey()).build()
				.parseClaimsJws(token).getBody();		
	}
	
	public <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
		return claimResolver.apply(extractAllClaims(token));
	}
	
	public String extractUsername(String token) {
		System.out.println("NS---> JWTSERVICE: extractUsername: "+extractClaim(token, (claims) -> claims.getSubject()));
		return extractClaim(token, (claims) -> claims.getSubject());
	}
	
	public Long extractUserId(String token) {
		return extractClaim(token, claims -> {
            Object val = claims.get("userId");
            System.out.println("NS---> JWTSERVICE: extractUserId: "+claims.get("userId"));
            if (val instanceof Number) return ((Number) val).longValue();
            return null;});
	}
	
	public String extractRole(String token) {
		System.out.println("NS---> JWTSERVICE: extractRole: "+extractClaim(token, claims -> claims.get("role", String.class)));
        return extractClaim(token, claims -> claims.get("role", String.class));
    }
	
	public Date extractExpiration(String token) {
		System.out.println("NS---> JWTSERVICE: extractExpiration: "+extractClaim(token, Claims::getExpiration));
        return extractClaim(token, Claims::getExpiration);
    }
	
	public boolean isTokenExpired(String token) {
		System.out.println("NS---> JWTSERVICE: istokenextractExpired: "+extractExpiration(token).before(new Date()));
        return extractExpiration(token).before(new Date());
    }
	
	public boolean isTokenValid(String token, String username) {
        try {
        	System.out.println("Secret key is: " + secretKey);
            System.out.println("Validating for username: " + username);
            final String extractedUsername = extractUsername(token);
            System.out.println("Extracted username: " + extractedUsername);
            return extractedUsername.equals(username) && !isTokenExpired(token);
        } catch (Exception e) {
            System.out.println(e);
            return false;
        }
    }
}
