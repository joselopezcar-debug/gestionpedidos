package com.tecsup.gestionpedidos.service.impl;

import com.tecsup.gestionpedidos.entity.AuditoriaLog;
import com.tecsup.gestionpedidos.repository.AuditoriaLogRepository;
import com.tecsup.gestionpedidos.service.AuditoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditoriaServiceImpl implements AuditoriaService {

    private final AuditoriaLogRepository auditoriaLogRepository;

    @Override
    public void registrar(String accion, String metodo) {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        String usuario = "ANONIMO";

        if (auth != null) {
            usuario = auth.getName();
        }

        AuditoriaLog log = new AuditoriaLog();

        log.setAccion(accion);
        log.setMetodo(metodo);
        log.setFecha(LocalDateTime.now());
        log.setUsuario(usuario);

        auditoriaLogRepository.save(log);

        System.out.println("AUDITORIA GUARDADA");
    }
}
