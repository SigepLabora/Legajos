package com.labora.group.sigep.advanced.presentacion.controlador.utilitarios;

import com.labora.group.sigep.advanced.dominio.constantes.CarpetaEnum;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@RestController
@RequestMapping(Url.API + Url.FOTO)
public class FotoControladorRest {
    @GetMapping("/jpg")
    public ResponseEntity<byte[]> foto(@RequestParam(name = "ruta")
                                           String nombreArchivo) throws IOException {
        var rutaBase = CarpetaEnum.FOTOS.ruta() + CarpetaEnum.SEPARADOR;
        File imagen = new File(rutaBase + nombreArchivo);
        if(!imagen.exists())
            imagen = new File(rutaBase + "default.jpg");

        if(imagen.exists()) {
            byte[] imageBytes = Files.readAllBytes(imagen.toPath());
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.IMAGE_JPEG);
            return new ResponseEntity<>(imageBytes, headers, HttpStatus.OK);
        }

        return ResponseEntity.notFound().build();
    }
}