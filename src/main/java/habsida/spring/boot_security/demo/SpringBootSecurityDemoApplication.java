package habsida.spring.boot_security.demo;

import habsida.spring.boot_security.demo.model.Role;
import habsida.spring.boot_security.demo.model.User;
import habsida.spring.boot_security.demo.repository.RoleRepository;
import habsida.spring.boot_security.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;


@SpringBootApplication
public class SpringBootSecurityDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootSecurityDemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner test(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			Role adminRole = new Role();
			adminRole.setRoleName("ROLE_ADMIN");
			Role userRole = new Role();
			userRole.setRoleName("ROLE_USER");
			roleRepository.save(adminRole);
			roleRepository.save(userRole);

			User admin = new User();
			admin.setUsername("admin");
			admin.setPassword(passwordEncoder.encode("admin"));
			admin.setFirstName("admin");
			admin.setUserAge(33);
			admin.setUserEmail("admin@admin");
			admin.setUserLastName("admin");
			admin.setRoles(Set.of(adminRole));
			userRepository.save(admin);

			User user = new User();
			user.setUsername("user");
			user.setPassword(passwordEncoder.encode("user"));
			user.setFirstName("user");
			user.setUserAge(33);
			user.setUserEmail("user@user");
			user.setUserLastName("user");
			user.setRoles(Set.of(userRole));
			userRepository.save(user);

		};
	}
}
