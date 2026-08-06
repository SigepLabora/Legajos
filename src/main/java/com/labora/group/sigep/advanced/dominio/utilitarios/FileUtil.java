package com.labora.group.sigep.advanced.dominio.utilitarios;

import com.labora.group.sigep.advanced.aplicacion.excepciones.SigepExcepcion;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public class FileUtil {
    private static final DateTimeFormatter PATRON_NOMBRE_ARCHIVO =
            DateTimeFormatter.ofPattern("yyyy-MM-dd 'a las' hh-mm-ss-SSS");

    public static String getNombreArchivoUnico() {
        return getNombreArchivoUnico(null);
    }

    public static String getNombreArchivoUnico(String extension) {
        var archivo = LocalDateTime.now().format(PATRON_NOMBRE_ARCHIVO);
        return Optional.ofNullable(extension)
                .filter(x -> !x.isBlank())
                .map(String::strip)
                .map(archivo::concat)
                .orElse(archivo);
    }

    public static boolean copiar(File archivo, String rutaDestino) {
        if(archivo == null || rutaDestino == null)
            return false;
        
        Path origen = archivo.toPath();
        Path destino = Paths.get(rutaDestino);

        File fileDestino = new File(rutaDestino);
        if(!fileDestino.exists())
            fileDestino.mkdirs();

        try {
            var copy = Files.copy(origen, destino, REPLACE_EXISTING);
            return copy != null;
        } catch(IOException e) {
            log.error(e.getMessage(), e);
            throw new SigepExcepcion(e.getMessage());
        }
    }
}