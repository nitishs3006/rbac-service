package in.myapp.rbac.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.myapp.rbac.dto.UserDTO.CreateManagerRequest;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest.CreateAdminRequest;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest.UpdateUserRequest;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest.UserResponse;
import in.myapp.rbac.dto.UserDTO.CreateStaffRequest;
import in.myapp.rbac.dto.UserDTO.CreateUserRequest;
import in.myapp.rbac.entity.Role;
import in.myapp.rbac.entity.User;
import in.myapp.rbac.exception.InsufficientPermissionException;
import in.myapp.rbac.exception.UserAlreadyExistsException;
import in.myapp.rbac.exception.UserNotFoundException;
import in.myapp.rbac.repository.UserRepository;


@Service
public class UserManagementService {
	private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
	public UserManagementService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	@Transactional
    public UserResponse createUser(CreateUserRequest req, Long creatorId, Role creatorRole) {
        if (creatorRole != Role.STAFF && creatorRole != Role.MANAGER && creatorRole != Role.ADMIN)
            throw new InsufficientPermissionException("Only STAFF, MANAGER, or ADMIN can create USERs");
        return createAccount(req.getUsername(), req.getEmail(), req.getPassword(), Role.USER, creatorId);
    }

    @Transactional
    public UserResponse createStaff(CreateStaffRequest req, Long creatorId, Role creatorRole) {
        if (creatorRole != Role.MANAGER && creatorRole != Role.ADMIN)
            throw new InsufficientPermissionException("Only MANAGER or ADMIN can create STAFF");
        return createAccount(req.getUsername(), req.getEmail(), req.getPassword(), Role.STAFF, creatorId);
    }

    @Transactional
    public UserResponse createManager(CreateManagerRequest req, Long creatorId, Role creatorRole) {
        if (creatorRole != Role.ADMIN)
            throw new InsufficientPermissionException("Only ADMIN can create MANAGER accounts");
        return createAccount(req.getUsername(), req.getEmail(), req.getPassword(), Role.MANAGER, creatorId);
    }

    @Transactional
    public UserResponse createByAdmin(CreateAdminRequest req, Long creatorId, Role creatorRole) {
        if (creatorRole != Role.ADMIN)
            throw new InsufficientPermissionException("Only ADMIN can use this endpoint");
        if (req.getTargetRole() == Role.USER)
            throw new InsufficientPermissionException("Use /create-user for USER creation");
        return createAccount(req.getUsername(), req.getEmail(),
                req.getPassword(), req.getTargetRole(), creatorId);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
    	System.out.println("NS DEBUG -> USERMANAGEMENTSERVICE ---------------------2");
    	System.out.println(id);
        return toResponse(findUserById(id));
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getUsersByRole(Role role) {
        return userRepository.findByRole(role).stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::toResponse).collect(Collectors.toList());
    }

    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest req, Role requesterRole) {
        User user = findUserById(id);
        if (requesterRole == Role.STAFF && user.getRole() != Role.USER)
            throw new InsufficientPermissionException("STAFF can only update USER accounts");
        if (req.getEmail() != null) {
            if (userRepository.existsByUseremail(req.getEmail())) {
                throw new UserAlreadyExistsException("Email already in use");
            }
            user.setUseremail(req.getEmail());
        }
        if (req.getEnabled() != null) user.setEnabled(req.getEnabled());
        return toResponse(userRepository.save(user));
    }

    private UserResponse createAccount(String username, String email,
                                        String password, Role role, Long creatorId) {
        if (userRepository.existsByUsername(username))
            throw new UserAlreadyExistsException("Username '" + username + "' already exists");
        if (userRepository.existsByUseremail(email))
            throw new UserAlreadyExistsException("Email '" + email + "' already in use");

        User user = new User();
        user.setUsername(username);
        user.setUseremail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);
        user.setCreatedBy(creatorId);
        User saved = userRepository.save(user);
        return toResponse(saved);
    }

    private User findUserById(Long id) {
    	System.out.println("NS DEBUG -> USERMANAGEMENTSERVICE ---------------------3");
    	System.out.println(id);
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + id));
    }

    public UserResponse toResponse(User user) {
        UserResponse r = new UserResponse();
        r.setId(user.getId());
        r.setUsername(user.getUsername());
        r.setEmail(user.getUseremail());
        r.setRole(user.getRole().name());
        r.setEnabled(user.getEnabled());
        r.setCreatedAt(user.getCreatedAt());
        r.setCreatedBy(user.getCreatedBy());
        return r;
    }
}

