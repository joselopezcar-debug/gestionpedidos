package com.tecsup.gestionpedidos.config;

import com.tecsup.gestionpedidos.entity.Usuario;
import com.tecsup.gestionpedidos.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (usuarioRepository.findByUsername("admin").isEmpty()) {

                Usuario admin = new Usuario();

                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole("ROLE_ADMIN");

                usuarioRepository.save(admin);

                System.out.println("Admin creado");
            }

            if (usuarioRepository.findByUsername("user").isEmpty()) {

                Usuario user = new Usuario();

                user.setUsername("user");
                user.setPassword(passwordEncoder.encode("user123"));
                user.setRole("ROLE_USER");

                usuarioRepository.save(user);

                System.out.println("User creado");
            }
        };
    }
}
