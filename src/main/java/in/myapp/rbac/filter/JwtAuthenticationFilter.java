package in.myapp.rbac.filter;


import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import in.myapp.rbac.security.CustomUserDetailsService;
import in.myapp.rbac.security.JwtService;
import java.io.IOException;

@Component
public class JwtAuthenticationFilter  extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final CustomUserDetailsService userDetailsService;
    
    

    public JwtAuthenticationFilter(JwtService jwtService, CustomUserDetailsService userDetailsService) {
		super();
		this.jwtService = jwtService;
		this.userDetailsService = userDetailsService;
	}



	@SuppressWarnings("deprecation")
	@Override
    protected void doFilterInternal(@NonNull HttpServletRequest request,
                                    @NonNull HttpServletResponse response,
                                    @NonNull FilterChain filterChain)
            throws ServletException, IOException {
		System.out.println("=== FILTER RUNNING === URI: " + request.getRequestURI());

        final String authHeader = request.getHeader("Authorization");
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        final String jwt = authHeader.substring(7);
        String username = null;
        try {
            username = jwtService.extractUsername(jwt);
            System.out.println("Extracted username: " + username);
        } catch (Exception e) {
            System.out.println("JWT parse error: " +e.getMessage());
            System.out.println("Filter catch: " + e.getClass().getName() + " - " + e.getMessage());
            System.out.println("Username after extraction: " + username);
        }

        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
            UserDetails userDetails = userDetailsService.loadUserByUsername(username);
            System.out.println("Loaded user: " + userDetails.getUsername());
            System.out.println("Token valid: " + jwtService.isTokenValid(jwt, userDetails.getUsername()));
            System.out.println("Authorities: " + userDetails.getAuthorities());
            if (jwtService.isTokenValid(jwt, userDetails.getUsername())) {
                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                userDetails, null, userDetails.getAuthorities());
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
                
                System.out.println(authHeader);
                System.out.println(jwt);
                System.out.println(username);
                System.out.println(jwtService.isTokenValid(jwt, userDetails.getUsername()));
                System.out.println(userDetails.getAuthorities());
            }
        }
        filterChain.doFilter(request, response);
        System.out.println("=== FILTER RUNNING DONE === URI: " + request.getRequestURI());
    }
}
