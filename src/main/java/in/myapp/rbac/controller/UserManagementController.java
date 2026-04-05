package in.myapp.rbac.controller;


import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest.CreateAdminRequest;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest.UpdateUserRequest;
import in.myapp.rbac.dto.UserDTO.CreateManagerRequest.UserResponse;
import in.myapp.rbac.dto.UserDTO.CreateStaffRequest;
import in.myapp.rbac.dto.UserDTO.CreateUserRequest;
import in.myapp.rbac.entity.Role;
import in.myapp.rbac.security.UserPrincipal;
import in.myapp.rbac.service.UserManagementService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserManagementController {
	private final UserManagementService userManagementService;
	
    public UserManagementController(UserManagementService userManagementService) {
		super();
		this.userManagementService = userManagementService;
	}

    @PostMapping("/create-user")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody CreateUserRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                userManagementService.createUser(request, principal.getId(),
                        Role.valueOf(principal.getRole())));
    }

    @PostMapping("/create-staff")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<UserResponse> createStaff(
            @Valid @RequestBody CreateStaffRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                userManagementService.createStaff(request, principal.getId(),
                        Role.valueOf(principal.getRole())));
    }

    @PostMapping("/create-manager")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> createManager(
            @Valid @RequestBody CreateManagerRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                userManagementService.createManager(request, principal.getId(),
                        Role.valueOf(principal.getRole())));
    }


    @PostMapping("/admin/create")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> adminCreate(
            @Valid @RequestBody CreateAdminRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                userManagementService.createByAdmin(request, principal.getId(),
                        Role.valueOf(principal.getRole())));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userManagementService.getUserById(id));
    }

    @GetMapping("/")
    @PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllUsers(
            @RequestParam(required = false, name = "role") Role role) {
        return ResponseEntity.ok(role != null
                ? userManagementService.getUsersByRole(role)
                : userManagementService.getAllUsers());
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getMyProfile(
            @AuthenticationPrincipal UserPrincipal principal) {
    	System.out.println("NS DEBUG -> USERMANAGEMENTCONTROLLER ---------------------1");
    	System.out.println("Principal: " + principal);
        System.out.println("Authorities: " + SecurityContextHolder.getContext()
                               .getAuthentication().getAuthorities());
        return ResponseEntity.ok(userManagementService.getUserById(principal.getId()));
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('STAFF','MANAGER','ADMIN')")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request,
            @AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(
                userManagementService.updateUser(id, request,
                        Role.valueOf(principal.getRole())));
    }

}
