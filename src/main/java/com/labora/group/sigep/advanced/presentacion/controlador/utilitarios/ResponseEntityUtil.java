package com.labora.group.sigep.advanced.presentacion.controlador.utilitarios;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

public class ResponseEntityUtil<T> extends ResponseEntity<T> {
    public static <T> ResponseEntity<T> created(T body) {
        return new ResponseEntityUtil<>(body, HttpStatus.CREATED);
    }

    public ResponseEntityUtil(T body, HttpStatusCode status) {
        super(body, status);
    }
}