package in.myapp.rbac.dto;
import jakarta.validation.constraints.NotBlank;

public class AuthDTO {

	public static class LoginRequest {
	
		@NotBlank(message = "Username is required")
		private String username;
	
		@NotBlank(message = "Password is required")
		private String password;

		public LoginRequest() {
			super();
		}

		public LoginRequest(String username, String password) {
			super();
			this.username = username;
			this.password = password;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}
	}

	
	public static class AuthResponse{
		private String accessToken;
		private String refreshToken;
		private String tokenType;
		private Long userId;
		private String username;
		private String role;
		
		public AuthResponse() {
			super();
		}

		public AuthResponse(String accessToken, String refreshToken, String tokenType, Long userId, String username,
				String role) {
			super();
			this.accessToken = accessToken;
			this.refreshToken = refreshToken;
			this.tokenType = tokenType;
			this.userId = userId;
			this.username = username;
			this.role = role;
		}

		public String getAccessToken() {
			return accessToken;
		}

		public void setAccessToken(String accessToken) {
			this.accessToken = accessToken;
		}

		public String getRefreshToken() {
			return refreshToken;
		}

		public void setRefreshToken(String refreshToken) {
			this.refreshToken = refreshToken;
		}

		public String getTokenType() {
			return tokenType;
		}

		public void setTokenType(String tokenType) {
			this.tokenType = tokenType;
		}

		public Long getUserId() {
			return userId;
		}

		public void setUserId(Long userId) {
			this.userId = userId;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}
	}
		
	public static class RefreshTokenRequest{
		private String refreshToken;

		public RefreshTokenRequest() {
			super();
		}

		public RefreshTokenRequest(String refreshToken) {
			super();
			this.refreshToken = refreshToken;
		}

		public String getRefreshToken() {
			return refreshToken;
		}
		
		public void setRefreshToken(String refreshToken) {
			this.refreshToken = refreshToken;
		}
			
	}
}
