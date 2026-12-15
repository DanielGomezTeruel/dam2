package org.example.springito.ui.interceptors;



import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.example.springito.domain.usecases.auth.IsAdminUseCase;
import org.example.springito.domain.usecases.auth.IsAuthenticatedUseCase;
import org.example.springito.domain.usecases.auth.LoginUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final IsAuthenticatedUseCase isAuthenticatedUseCase;
    private final IsAdminUseCase isAdminUseCase;
    private final ObjectMapper objectMapper;

    public AuthInterceptor(LoginUseCase loginUseCase, IsAuthenticatedUseCase isAuthenticatedUseCase, IsAdminUseCase isAdminUseCase, ObjectMapper objectMapper) {
        this.isAuthenticatedUseCase = isAuthenticatedUseCase;
        this.isAdminUseCase = isAdminUseCase;
        this.objectMapper = objectMapper;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (!(handler instanceof HandlerMethod handlerMethod)) {
            return true;
        }
        request.getHeader("Authorization");

        request.setAttribute("rol","admin");



        RequiresAuth requiresAuth = handlerMethod.getMethodAnnotation(RequiresAuth.class);

        // Si tiene anotación @RequiresAuth, usarla
        if (requiresAuth != null) {
            if (!isAuthenticatedUseCase.isAuthenticated(request.getSession())) {
                sendJsonError(response, HttpStatus.UNAUTHORIZED, "Debe iniciar sesión");
                return false;
            }

            if (requiresAuth.admin() && !isAdminUseCase.isAdmin(request.getSession())) {
                sendJsonError(response, HttpStatus.FORBIDDEN, "Acceso denegado");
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
