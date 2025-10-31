package com.Parcial_Multiplataforma.SysGestion.controller;

import com.Parcial_Multiplataforma.SysGestion.dto.LoginRequest;
import com.Parcial_Multiplataforma.SysGestion.dto.LoginResponse;
import com.Parcial_Multiplataforma.SysGestion.model.User;
import com.Parcial_Multiplataforma.SysGestion.repository.UserRepository;
import com.Parcial_Multiplataforma.SysGestion.service.JwtService;
import com.Parcial_Multiplataforma.SysGestion.service.TokenBlacklistService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "API para autenticación y generación de tokens JWT")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final TokenBlacklistService tokenBlacklistService;

    @Operation(summary = "Iniciar sesión", description = "Autentica un usuario y genera un token JWT")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Login exitoso, token JWT generado"),
            @ApiResponse(responseCode = "401", description = "Credenciales inválidas", content = @Content),
            @ApiResponse(responseCode = "400", description = "Datos inválidos", content = @Content)
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con email: " + request.getEmail()));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta para el usuario: " + request.getEmail());
        }

        String token = jwtService.generateToken(user);
        
        return ResponseEntity.ok(new LoginResponse(
                token,
                "Bearer",
                user.getEmail(),
                user.getRole().name()
        ));
    }

    @Operation(summary = "Cerrar sesión", description = "Invalida el token JWT actual. El cliente debe eliminar el token del almacenamiento local también.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Logout exitoso"),
            @ApiResponse(responseCode = "401", description = "No autorizado", content = @Content)
    })
    @SecurityRequirement(name = "bearerAuth")
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            // Agregar el token a la lista negra
            tokenBlacklistService.blacklistToken(token);
            
            Map<String, String> response = new HashMap<>();
            response.put("message", "Logout exitoso. El token ha sido invalidado.");
            return ResponseEntity.ok(response);
        }
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "No se proporcionó token válido.");
        return ResponseEntity.ok(response);
    }
}

