package com.labora.group.sigep.advanced.presentacion.controlador.utilitarios;

import com.labora.group.sigep.advanced.dominio.constantes.MesEnum;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.aplicacion.casouso.combo.CondicionLaboralComboServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.combo.DependenciaComboServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.combo.RegimenLaboralComboServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.combo.TipoSedeComboServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = Url.API + Url.COMBO)
@RequiredArgsConstructor
public class ComboControladorRest {
    private final TipoSedeComboServicio tipoSedeComboServicio;
    private final DependenciaComboServicio dependenciaComboServicio;
    private final RegimenLaboralComboServicio regimenLaboralComboServicio;
    private final CondicionLaboralComboServicio condicionLaboralComboServicio;

    @GetMapping("/meses")
    public List<ComboDto> meses() {
        return MesEnum.lista();
    }

    @GetMapping("/tipo-sede")
    public List<ComboDto> tipoSede() {
        return tipoSedeComboServicio.listarVigentes();
    }

    @GetMapping("/dependencia")
    public List<ComboDto> dependencia() {
        return dependenciaComboServicio.listarVigentes();
    }

    @GetMapping("/dependencia/por-tipo-sede/{idTipoSede}")
    public List<ComboDto> dependenciaPorTipoSede(@PathVariable int idTipoSede) {
        return dependenciaComboServicio.listarVigentesPorTipoSede(idTipoSede);
    }

    @GetMapping("/regimen-laboral")
    public List<ComboDto> regimenLaboral() {
        return regimenLaboralComboServicio.listarVigentes();
    }

    @GetMapping("/condicion-laboral")
    public List<ComboDto> condicionLaboral() {
        return condicionLaboralComboServicio.listarVigentes();
    }

    @GetMapping("/condicion-laboral/por-regimen-laboral/{idRegimenLaboral}")
    public List<ComboDto> condicionLaboralPorRegimenLaboral(@PathVariable int idRegimenLaboral) {
        return condicionLaboralComboServicio.listarVigentesPorRegimenLaboral(idRegimenLaboral);
    }
}