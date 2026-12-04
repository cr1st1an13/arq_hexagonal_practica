package com.formacion.infraesructure.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import io.micrometer.observation.Observation;
import io.micrometer.observation.ObservationRegistry;

@Aspect
@Component
public class LayerTracingAspect {

    private final ObservationRegistry registry;

    public LayerTracingAspect(ObservationRegistry registry) {
        this.registry = registry;
    }

    @Around("within(@org.springframework.stereotype.Service *) || within(@org.springframework.stereotype.Repository *)")
    public Object traceInternalLayers(ProceedingJoinPoint joinPoint) throws Throwable {
        String spanName = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();

        return Observation.createNotStarted(spanName, registry).observeChecked(() -> {
            return joinPoint.proceed();
        });
    }
}
