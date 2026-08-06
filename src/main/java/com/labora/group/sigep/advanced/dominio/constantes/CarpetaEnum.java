package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.Getter;
import lombok.Setter;

import java.io.File;

@Getter
public enum CarpetaEnum {
    LEGAJO("Empleado//Legajos"),
    FOTOS("fotos");

    @Setter
    private static String ip;

    @Setter
    private static String base;

    public static final Character SEPARADOR = File.separatorChar;
    private static String RUTA_BASE = "";
    private final String valor;

    CarpetaEnum(String valor) {
        this.valor = valor;
    }

    public static void configurar() {
        var sistemaOperativo = System.getProperty("os.name").toLowerCase();
        var esWindows = sistemaOperativo.contains("win");

        var rutaBase = new StringBuilder();
        if(esWindows)
            rutaBase.append(SEPARADOR);
        rutaBase.append(SEPARADOR);
        rutaBase.append(ip);
        rutaBase.append(SEPARADOR);
        rutaBase.append(base);
        rutaBase.append(SEPARADOR);
        RUTA_BASE = rutaBase.toString();
    }

    public String ruta() {
        return RUTA_BASE + valor;
    }

    public String ruta(String... archivos) {
        StringBuilder sb = new StringBuilder(ruta());
        for(String archivo : archivos)
            sb.append(SEPARADOR).append(archivo);
        return sb.toString();
    }

    public String carpeta() {
        return valor;
    }
}