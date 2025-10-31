package com.Parcial_Multiplataforma.SysGestion.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Servicio para manejar la lista negra de tokens JWT invalidados.
 * En una aplicación de producción, esto debería usar Redis o una base de datos
 * para persistir entre reinicios y en múltiples instancias.
 */
@Service
public class TokenBlacklistService {

    private final Set<String> blacklistedTokens = ConcurrentHashMap.newKeySet();

    /**
     * Agrega un token a la lista negra
     */
    public void blacklistToken(String token) {
        blacklistedTokens.add(token);
    }

    /**
     * Verifica si un token está en la lista negra
     */
    public boolean isTokenBlacklisted(String token) {
        return blacklistedTokens.contains(token);
    }

    /**
     * Limpia tokens expirados de la lista negra cada hora
     * (En producción, usaría la fecha de expiración del token)
     */
    @Scheduled(fixedRate = 3600000) // Cada hora
    public void cleanupExpiredTokens() {
        // En producción, aquí verificarías la expiración de cada token
        // y eliminarías los expirados para no llenar la memoria
        if (blacklistedTokens.size() > 10000) {
            blacklistedTokens.clear(); // Limpieza simple, en producción sería más sofisticado
        }
    }
}

