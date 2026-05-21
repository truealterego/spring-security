package habsida.spring.boot_security.demo.repository;


import habsida.spring.boot_security.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    void deleteById(Long id);
    User findByUsername(String username);
}
