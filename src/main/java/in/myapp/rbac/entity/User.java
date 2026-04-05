package in.myapp.rbac.entity;

import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="userid")
	private Long id;
	
	@Column(name="",nullable = false, unique = true)
	private String username;
	
	@Column(nullable = false, unique = true)
	private String useremail;
	
	@Column(name = "userpassword",nullable = false)
	private String password;
	
	@Enumerated(EnumType.STRING)
	@Column(name="userrole")
	private Role role;
	
	@Column(name="enabled",nullable = false)
	private Boolean enabled = true;
	
	@CreationTimestamp
	@Column(name="createdat")
	private LocalDateTime createdAt;
	
	@CreationTimestamp
	@Column(name="updatedat")
	private LocalDateTime updatedAt;
	
	@Column(name="createdby",nullable = false)
	private Long createdBy;

	public User() {
		super();
	}

	public User(Long id, String username, String useremail, String password, Role role, Boolean enabled,
			LocalDateTime createdAt, LocalDateTime updatedAt, Long createdBy) {
		super();
		this.id = id;
		this.username = username;
		this.useremail = useremail;
		this.password = password;
		this.role = role;
		this.enabled = enabled;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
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

	public String getUseremail() {
		return useremail;
	}

	public void setUseremail(String useremail) {
		this.useremail = useremail;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public Boolean getEnabled() {
		return enabled;
	}

	public void setEnabled(Boolean enabled) {
		this.enabled = enabled;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Long getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
	
	
	
	
}
