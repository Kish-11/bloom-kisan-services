package bloomkisan.app.repository;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import bloomkisan.app.model.User;

@Repository
public interface UserRepo extends JpaRepository<User, UUID>{

    @Query("SELECT CASE WHEN COUNT(u) > 0 THEN true ELSE false END FROM User u WHERE u.email = :email")
    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}
