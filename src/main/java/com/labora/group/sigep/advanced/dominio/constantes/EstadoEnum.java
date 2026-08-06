package com.labora.group.sigep.advanced.dominio.constantes;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import com.labora.group.sigep.advanced.dominio.modelo.Estado;
import lombok.AllArgsConstructor;
import lombok.ToString;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@AllArgsConstructor
@ToString
public enum EstadoEnum {
    TODOS(-1, "Todos"), SELECCIONE(0, "Seleccione"),
    REPROGRAMADO(2, "Reprogramado"), APROBADO(4, "Aprobado"),
    SUSPENDIDO(5, "Suspendido"), PENDIENTE(6, "Pendiente"),
    EN_PROGRESO(8, "En Progreso"), ENVIADO(9, "Enviado"),
    ADENDAS(15, "Renovación"), ELIMINADO(17, "Eliminado"),
    RECHAZADO(18, "Rechazado"),
    VIGENTE(22, "Vigente"), NO_VIGENTE(23, "No Vigente"),
    CULMINADO(29, "Culminado"),
    ABIERTO(37, "Abierto"), CERRADO(38, "Cerrado"),
    NO_EJECUTADO(43, "No Ejecutado"),
    EN_ATENCION_POR_RRHH(49, "En atención por rrhh"),
    ATENDIDO(50, "Atendido"), NO_PROCEDE(51, "No Procede"),
    TEMPORAL(59, "Temporal");

    private final int id;
    private final String valor;

    private static final Map<Integer, EstadoEnum> MAPA_ID;
    private static final Map<String, EstadoEnum> MAPA_VALOR;

    static  {
        MAPA_ID = Stream.of(values())
                .collect(Collectors.toMap(x -> x.id(), Function.identity()));
        MAPA_VALOR = Stream.of(values())
                .collect(Collectors.toMap(x -> x.valor(), Function.identity()));
    }

    public static EstadoEnum buscarPorId(Integer id) {
        return Optional.ofNullable(id)
                .filter(MAPA_ID::containsKey)
                .map(MAPA_ID::get)
                .orElse(null);
    }

    public static Optional<EstadoEnum> buscarPorValor(String valor) {
        return Optional.ofNullable(valor)
                .filter(MAPA_VALOR::containsKey)
                .map(MAPA_VALOR::get);
    }

    public int id() {
        return id;
    }

    public String valor() {
        return valor;
    }

    public EstadoDto dto() {
        return EstadoDto.builder()
                .id(id)
                .descripcion(valor)
                .build();
    }

    public Estado entidad() {
        return Estado.builder()
                .id(id)
                .descripcion(valor)
                .build();
    }
}