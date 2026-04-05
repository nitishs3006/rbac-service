package in.myapp.rbac.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import in.myapp.rbac.entity.Role;
import in.myapp.rbac.entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
	Optional<User> findByUsername(String username);
	Optional<User> findByUseremail(String useremail);
	Boolean existsByUsername(String useremail);
	Boolean existsByUseremail(String useremail);
	List<User> findByRole(Role role);
}
