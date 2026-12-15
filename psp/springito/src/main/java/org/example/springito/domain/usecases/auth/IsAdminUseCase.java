package org.example.springito.domain.usecases.auth;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class IsAdminUseCase {
    public boolean isAdmin(HttpSession session) {
        String rol = getRolFromSession(session);
        return "ADMIN".equals(rol);
    }
    public String getRolFromSession(HttpSession session) {
        return (String) session.getAttribute("rol");
    }

}
