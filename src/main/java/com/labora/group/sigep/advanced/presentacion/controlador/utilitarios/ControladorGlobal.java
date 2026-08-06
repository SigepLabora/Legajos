package com.labora.group.sigep.advanced.presentacion.controlador.utilitarios;

import com.labora.group.sigep.advanced.aplicacion.excepciones.NoExisteExcepcion;
import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import com.labora.group.sigep.advanced.aplicacion.excepciones.SigepExcepcion;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.Collections;

import static java.util.Optional.ofNullable;

@ControllerAdvice
@Slf4j
public class ControladorGlobal {
    @ModelAttribute("nombre_usuario")
    public String nombreUsuario(HttpSession session) {
        return ofNullable(session.getAttribute(Constantes.USUARIO_SESION))
                .filter(Usuario.class::isInstance)
                .map(Usuario.class::cast)
                .map(Usuario::getNombre)
                .orElse(null);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public String capturar(NoResourceFoundException e) {
        return "error";
    }

    @ExceptionHandler(NoExisteExcepcion.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<Object> capturar(NoExisteExcepcion e) {
        log.error(e.getMessage(), e);
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(SigepExcepcion.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> capturar(SigepExcepcion e) {
        log.error(e.getMessage(), e);
        return ResponseEntity.badRequest()
                .body(Collections.singletonMap("error", e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Object> validar(MethodArgumentNotValidException e) {
        log.debug(e.getMessage(), e);
        return ResponseEntity.badRequest()
                .body(e.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(DefaultMessageSourceResolvable::getDefaultMessage)
                        .toList());
    }

    @ExceptionHandler(Exception.class)
    @ResponseBody
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<Object> capturar(Exception e) {
        log.error(e.getMessage(), e);
        return ResponseEntity.internalServerError()
                .body(Collections.singletonMap("error", e.getMessage()));
    }
}