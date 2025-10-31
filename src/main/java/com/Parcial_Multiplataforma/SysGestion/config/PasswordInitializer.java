package com.Parcial_Multiplataforma.SysGestion.config;

import com.Parcial_Multiplataforma.SysGestion.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class PasswordInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Actualizar contraseñas de usuarios iniciales si los hashes son placeholders o inválidos
        userRepository.findByEmail("admin@university.edu").ifPresent(user -> {
            String currentHash = user.getPassword();
            // Si el hash es un placeholder o inválido, actualizarlo
            if (currentHash == null || currentHash.contains("TEMP_HASH_PLACEHOLDER") || 
                currentHash.length() < 50 || !currentHash.startsWith("$2a$")) {
                user.setPassword(passwordEncoder.encode("admin123"));
                userRepository.save(user);
                log.info("✓ Contraseña del usuario admin@university.edu inicializada (password: admin123)");
            }
        });

        userRepository.findByEmail("professor@university.edu").ifPresent(user -> {
            String currentHash = user.getPassword();
            if (currentHash == null || currentHash.contains("TEMP_HASH_PLACEHOLDER") || 
                currentHash.length() < 50 || !currentHash.startsWith("$2a$")) {
                user.setPassword(passwordEncoder.encode("prof123"));
                userRepository.save(user);
                log.info("✓ Contraseña del usuario professor@university.edu inicializada (password: prof123)");
            }
        });

        userRepository.findByEmail("student@university.edu").ifPresent(user -> {
            String currentHash = user.getPassword();
            if (currentHash == null || currentHash.contains("TEMP_HASH_PLACEHOLDER") || 
                currentHash.length() < 50 || !currentHash.startsWith("$2a$")) {
                user.setPassword(passwordEncoder.encode("student123"));
                userRepository.save(user);
                log.info("✓ Contraseña del usuario student@university.edu inicializada (password: student123)");
            }
        });
    }
}

