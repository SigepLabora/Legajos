package com.labora.group.sigep.advanced.infraestructura.configuracion;

import com.labora.group.sigep.advanced.dominio.constantes.CarpetaEnum;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import jakarta.annotation.PostConstruct;

@Data
@Configuration
@ConfigurationProperties(prefix = "rutas")
public class RutasConfig {
    private String base;
    private String ip;

    @PostConstruct
    public void init() {
        CarpetaEnum.setIp(ip);
        CarpetaEnum.setBase(base);
        CarpetaEnum.configurar();
    }
}