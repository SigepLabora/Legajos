package com.labora.group.sigep.advanced.infraestructura.interceptores;

import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AutenticacionInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute(Constantes.USUARIO_SESION) == null) {
            response.sendRedirect(request.getContextPath() + Url.EXPIRADO);
            return false;
        }

        return true;
    }
}