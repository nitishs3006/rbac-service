package in.myapp.rbac.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import in.myapp.rbac.entity.Role;
import in.myapp.rbac.entity.User;
import in.myapp.rbac.repository.UserRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
		super();
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("nitish")) {
            User admin = new User();
            admin.setUsername("nitish");
            admin.setUseremail("nitish@test.com");
            admin.setPassword(passwordEncoder.encode("1234"));
            admin.setRole(Role.ADMIN);
            admin.setCreatedBy(1L);
            userRepository.save(admin);
        }
    }

}
