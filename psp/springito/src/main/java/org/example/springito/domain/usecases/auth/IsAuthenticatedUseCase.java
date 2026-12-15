package org.example.springito.domain.usecases.auth;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class IsAuthenticatedUseCase {
    public boolean isAuthenticated(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }
}
