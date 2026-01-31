package bloomkisan.app.repository;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import bloomkisan.app.model.user;

@Repository
public interface UserRepo extends JpaRepository<user, UUID>{
    
}
