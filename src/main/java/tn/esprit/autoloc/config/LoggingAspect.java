package tn.esprit.autoloc.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@Aspect
@Slf4j
public class LoggingAspect {
    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void LogBefore(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        Object[]args = joinPoint.getArgs();
        log.info("[AVANT] Méthode appelée : {} | Paramètres : {}" ,methodName, Arrays.toString(args));
    }
    @After("execution(* tn.esprit.autoloc.service..*(..))")
    public void logAfter(JoinPoint joinPoint) {
        String methodeName = joinPoint.getSignature().getName();
        log.info("[APRÈS] Fin d'exécution de la méthode : {}", methodeName);
    }
    }

