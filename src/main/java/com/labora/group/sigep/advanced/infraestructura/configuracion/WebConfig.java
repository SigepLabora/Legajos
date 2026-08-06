package com.labora.group.sigep.advanced.infraestructura.configuracion;

import com.labora.group.sigep.advanced.infraestructura.interceptores.AutenticacionInterceptor;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private AutenticacionInterceptor interceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(interceptor)
                .addPathPatterns("/**")
                .excludePathPatterns("/", "/error", "/css/**", "/js/**",
                        Url.INDEX_RUTA,
                        Url.AUTENTICAR,
                        Url.DESAUTENTICAR,
                        Url.EXPIRADO);
    }
}