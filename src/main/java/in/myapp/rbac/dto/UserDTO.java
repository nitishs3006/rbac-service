package in.myapp.rbac.dto;

import java.time.LocalDateTime;

import in.myapp.rbac.entity.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UserDTO {
	
	public static class CreateUserRequest{
		
		@NotBlank @Size(min=3, max=50)
		private String username;
		
		@NotBlank @Email
		private String email;
		
		@NotBlank @Size(min=8)
		private String password;

		public CreateUserRequest() {
			super();
		}

		public CreateUserRequest(@NotBlank @Size(min = 3, max = 50) String username, @NotBlank @Email String email,
				@NotBlank @Size(min = 8) String password) {
			super();
			this.username = username;
			this.email = email;
			this.password = password;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getEmail() {
			return email;
		}

		public void setEmail(String email) {
			this.email = email;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}
	}
	
	public static class CreateStaffRequest {
        @NotBlank @Size(min = 3, max = 50)
        private String username;
        @NotBlank @Email
        private String email;
        @NotBlank @Size(min = 8)
        private String password;
		public CreateStaffRequest() {
			super();
		}
		public CreateStaffRequest(@NotBlank @Size(min = 3, max = 50) String username, @NotBlank @Email String email,
				@NotBlank @Size(min = 8) String password) {
			super();
			this.username = username;
			this.email = email;
			this.password = password;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		} 
    }
	
	public static class CreateManagerRequest {
        @NotBlank @Size(min = 3, max = 50)
        private String username;
        @NotBlank @Email
        private String email;
        @NotBlank @Size(min = 8)
        private String password;
		public CreateManagerRequest() {
			super();
		}
		public CreateManagerRequest(@NotBlank @Size(min = 3, max = 50) String username, @NotBlank @Email String email,
				@NotBlank @Size(min = 8) String password) {
			super();
			this.username = username;
			this.email = email;
			this.password = password;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
        
		public static class CreateAdminRequest {
	        
			@NotBlank @Size(min = 3, max = 50)
	        private String username;
	        @NotBlank @Email
	        private String email;
	        @NotBlank @Size(min = 8)
	        private String password;
	        @NotNull(message = "Target role is required")
	        private Role targetRole;

			public CreateAdminRequest() {
				super();
			}

			public CreateAdminRequest(@NotBlank @Size(min = 3, max = 50) String username, @NotBlank @Email String email,
					@NotBlank @Size(min = 8) String password,
					@NotNull(message = "Target role is required") Role targetRole) {
				super();
				this.username = username;
				this.email = email;
				this.password = password;
				this.targetRole = targetRole;
			}

			public String getUsername() {
				return username;
			}

			public void setUsername(String username) {
				this.username = username;
			}

			public String getEmail() {
				return email;
			}

			public void setEmail(String email) {
				this.email = email;
			}

			public String getPassword() {
				return password;
			}

			public void setPassword(String password) {
				this.password = password;
			}

			public Role getTargetRole() {
				return targetRole;
			}

			public void setTargetRole(Role targetRole) {
				this.targetRole = targetRole;
			}
	    }
		
		public static class UserResponse {
	        
			private Long id;
	        private String username;
	        private String email;
	        private String role;
	        private boolean enabled;
	        private LocalDateTime createdAt;
	        private Long createdBy;
			public UserResponse() {
				super();
			}
			public UserResponse(Long id, String username, String email, String role, boolean enabled,
					LocalDateTime createdAt, Long createdBy) {
				super();
				this.id = id;
				this.username = username;
				this.email = email;
				this.role = role;
				this.enabled = enabled;
				this.createdAt = createdAt;
				this.createdBy = createdBy;
			}
			public Long getId() {
				return id;
			}
			public void setId(Long id) {
				this.id = id;
			}
			public String getUsername() {
				return username;
			}
			public void setUsername(String username) {
				this.username = username;
			}
			public String getEmail() {
				return email;
			}
			public void setEmail(String email) {
				this.email = email;
			}
			public String getRole() {
				return role;
			}
			public void setRole(String role) {
				this.role = role;
			}
			public boolean isEnabled() {
				return enabled;
			}
			public void setEnabled(boolean enabled) {
				this.enabled = enabled;
			}
			public LocalDateTime getCreatedAt() {
				return createdAt;
			}
			public void setCreatedAt(LocalDateTime createdAt) {
				this.createdAt = createdAt;
			}
			public Long getCreatedBy() {
				return createdBy;
			}
			public void setCreatedBy(Long createdBy) {
				this.createdBy = createdBy;
			}	        
	    }
		public static class UpdateUserRequest {
	        @Email
	        private String email;
	        private Boolean enabled;
			public UpdateUserRequest() {
				super();
			}
			public UpdateUserRequest(@Email String email, Boolean enabled) {
				super();
				this.email = email;
				this.enabled = enabled;
			}
			public String getEmail() {
				return email;
			}
			public void setEmail(String email) {
				this.email = email;
			}
			public Boolean getEnabled() {
				return enabled;
			}
			public void setEnabled(Boolean enabled) {
				this.enabled = enabled;
			}
	    }
    }

}
