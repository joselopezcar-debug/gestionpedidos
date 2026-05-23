package com.tecsup.gestionpedidos.aspect;

import com.tecsup.gestionpedidos.entity.AuditoriaLog;
import com.tecsup.gestionpedidos.repository.AuditoriaLogRepository;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;

@Aspect
@Component
@RequiredArgsConstructor
public class AuditoriaAspect {

    private final AuditoriaLogRepository auditoriaLogRepository;

    @After("execution(* com.tecsup.gestionpedidos.controller.*.*(..))")
    public void registrarAuditoria(JoinPoint joinPoint) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        String usuario = auth.getName();

        AuditoriaLog log = new AuditoriaLog();

        log.setAccion("Acceso a endpoint");

        log.setMetodo(joinPoint.getSignature().getName());

        log.setFecha(LocalDateTime.now());

        log.setUsuario(usuario);

        auditoriaLogRepository.save(log);

        System.out.println("AUDITORIA GUARDADA");
    }
}
