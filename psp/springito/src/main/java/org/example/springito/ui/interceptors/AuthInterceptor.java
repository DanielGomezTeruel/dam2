package org.example.springito.ui.interceptors;



import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import org.example.springito.domain.usecases.auth.IsAuthenticatedUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final IsAuthenticatedUseCase isAuthenticatedUseCase;
    private final ObjectMapper objectMapper;

    public AuthInterceptor(IsAuthenticatedUseCase isAuthenticatedUseCase, ObjectMapper objectMapper) {
        this.isAuthenticatedUseCase = isAuthenticatedUseCase;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }

        RequiresAuth requiresAuth = handlerMethod.getMethodAnnotation(RequiresAuth.class);
        if (requiresAuth == null) {
            requiresAuth = handlerMethod.getBeanType().getAnnotation(RequiresAuth.class);
        }
        // Si tiene anotación @RequiresAuth, usarla
        if (requiresAuth != null) {
            if (!isAuthenticatedUseCase.isAuthenticated(request.getSession())) {
                sendJsonError(response, HttpStatus.UNAUTHORIZED, "Debe iniciar sesión");
                return false;
            }
        }
        return true;
    }


    private void sendJsonError(HttpServletResponse response, HttpStatus status, String message) throws Exception {
        response.setStatus(status.value());
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(objectMapper.writeValueAsString(Map.of("message", message)));
    }
}
