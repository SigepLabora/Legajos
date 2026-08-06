import { apiMeses, apiTipoSede, apiDependenciaPorTipoSede,
 apiDependencia, apiRegimenLaboral, apiCondicionLaboral,
 apiCondicionLaboralPorRegimenLaboral } from '/js/utilitarios/combos.js';
import { FILAS_POR_PAGINA } from '/js/utilitarios/constantes.js';
import { cargarPaginado } from '/js/utilitarios/paginado.js';
import { convertirEnJson, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD } from '/js/utilitarios/api.js';
import { llenarDatosModalAdministrador } from './modal/modal_administrador.js';

const URI_BASE = '/api/administrador_legajo';
const PERIODO_POR_ANIO = 1;
const URI_COMBOS = '/api/combo';
const CONTADOR_URI = `${URI_BASE}/contar`;
const ESTADOS_POR_EMPLEADO_URI = `${URI_BASE}/estados/por-empleado`;
const ESTADOS_POR_LEGAJO_URI = `${URI_BASE}/estados/por-legajo`;
const LISTAR_URI = `${URI_BASE}/listar`;
const VER_FILE_URI = `${URI_BASE}/ver-file/`;
const TODOS = 'Todos';
const TODAS = 'Todas';
const ARGUMENTOS_COMBO = {method: GET_METHOD, headers: HEADER_APPLICATION_JSON}

const formularioLegajo = document.getElementById('formulario-legajo');
const tblLegajos = document.getElementById('tbl-legajos');
const chkFiltroPeriodo = document.getElementsByName('filtroPeriodo')[0];
const bgPeriodos = document.getElementsByName('modoPeriodo');
const spAnio = document.getElementsByName('anio')[0];
const cboEstadoEmpleados = document.getElementsByName('estado-empleado')[0];
const cboEstadoLegajos = document.getElementsByName('estado-legajos')[0];
const cboMes = document.getElementsByName('mes')[0];
const dchDesde = document.getElementsByName('desde')[0];
const dchHasta = document.getElementsByName('hasta')[0];
const cboTipoSede = document.getElementsByName('tipo-sede')[0];
const cboDependencia = document.getElementsByName('dependencia')[0];
const cboRegimenLaboral = document.getElementsByName('regimen-laboral')[0];
const cboCondicionLaboral = document.getElementsByName('condicion-laboral')[0];
const txtDatosPersonales = document.getElementsByName('datosPersonales')[0];
const navPaginado = document.getElementById('nav-paginado');

window.addEventListener("load", function() {
    chkFiltroPeriodo.checked = false;
    document.querySelector('input[type="radio"][name="modoPeriodo"][value="1"]').checked = false;

    spAnio.value = new Date().getFullYear();
    bgPeriodos.forEach(x => activarEvento(x));
    activarEvento(chkFiltroPeriodo, spAnio, cboMes, dchDesde,dchHasta,
        cboDependencia, cboCondicionLaboral, txtDatosPersonales,
        cboEstadoEmpleados
    );

    cboTipoSede.addEventListener("change", () => {
        actualizarDependencias();
        actualizarFormulario();
    })
    cboRegimenLaboral.addEventListener("change", () => {
        actualizarCondicionesLaborales();
        actualizarFormulario();
    })

    apiMeses().then(response => agregarDatosAlCombo(response, cboMes));
    apiTipoSede().then(response => agregarDatosAlCombo(response, cboTipoSede));
    apiDependencia().then(response => agregarDatosAlCombo(response, cboDependencia));
    apiRegimenLaboral().then(response => agregarDatosAlCombo(response, cboRegimenLaboral));
    apiCondicionLaboral().then(response => agregarDatosAlCombo(response, cboCondicionLaboral));

    fetch(ESTADOS_POR_LEGAJO_URI, {
        method: POST_METHOD,
        headers: HEADER_APPLICATION_JSON,
    }).then(response => convertirEnJson(response))
    .then(response => agregarDatosAlCombo(response, cboEstadoLegajos));

    fetch(ESTADOS_POR_EMPLEADO_URI, {
        method: POST_METHOD,
        headers: HEADER_APPLICATION_JSON,
    }).then(response => convertirEnJson(response))
    .then(response => {
        agregarDatosAlCombo(response, cboEstadoEmpleados);
        actualizarFormulario();
    });
});

formularioLegajo.addEventListener("submit", function(event) {
    event.preventDefault();
    actualizarFormulario();
});

function activarEvento() {
    for(let i = 0; i < arguments.length; i++)
        if(arguments[i])
            arguments[i].addEventListener("change", () => actualizarFormulario());
}

function agregarDatosAlCombo(lista, combo) {
    if(!combo)
        return;

    combo.innerHTML = '';
    lista.forEach(x => {
        var nuevaOpcion = document.createElement("option");
        nuevaOpcion.value = x.id;
        nuevaOpcion.text = x.abreviatura;
        combo.appendChild(nuevaOpcion);
    });
}

function actualizarDependencias() {
    const idTipoSede = cboTipoSede.value;
    if(idTipoSede > 0) {
        apiDependenciaPorTipoSede(idTipoSede).then(response => agregarDatosAlCombo(response, cboDependencia));
        console.log("a");
    } else {
        apiDependencia().then(response => agregarDatosAlCombo(response, cboDependencia));
        console.log("b");
    }
}

function actualizarCondicionesLaborales() {
    const idRegimenLaboral = cboRegimenLaboral.value;
    if(idRegimenLaboral > 0)
        apiCondicionLaboralPorRegimenLaboral(idRegimenLaboral).then(response => agregarDatosAlCombo(response, cboCondicionLaboral));
    else
        apiCondicionLaboral().then(response => agregarDatosAlCombo(response, cboCondicionLaboral));
}

function actualizarFormulario(paginaActual = 0) {
    const filtros = getFiltros(paginaActual);
    if(!filtros)
        return;

    tblLegajos.innerHTML = '';

    const apiContador = () => fetch(CONTADOR_URI, {
        method: POST_METHOD,
        headers: HEADER_APPLICATION_JSON,
        body: filtros
    }).then(response => convertirEnJson(response));

    apiContador().then(contador => {
        cargarPaginado(navPaginado, paginaActual, contador, actualizarPaginado, filtros);
        if(contador > 0)
            actualizarPaginado(paginaActual, contador, filtros);
    }).catch(error => console.log("Error al llamar al servicio contador =>", error));
}

function actualizarPaginado(paginaActual, contador, filtros) {
    cargarPaginado(navPaginado, paginaActual, contador, actualizarPaginado, filtros);
    if(contador > 0) {
        fetch(LISTAR_URI, {
            method: POST_METHOD,
            headers: HEADER_APPLICATION_JSON,
            body: filtros
        }).then(response => convertirEnJson(response))
        .then(lista => cargarDatosEnLaTabla(paginaActual, contador, lista))
        .catch(error => console.log("Error al llamar al servicio listar", error));
   }
}

function getFiltros(paginaActual) {
    const filtradoPorPeriodo = chkFiltroPeriodo.checked;
    let valorSeleccionado = 0;
    if(filtradoPorPeriodo) {
        for(const radio of bgPeriodos) {
            if(radio.checked) {
                valorSeleccionado = radio.value;
                break;
            }
        }

        if(!valorSeleccionado) {
            alert("Seleccione periodo");
            return;
        }
    }

    const modoPeriodo = valorSeleccionado;
    const anio = spAnio.value;
    const mes = cboMes.value;
    const idTipoSede = cboTipoSede.value;
    const idDependencia = cboDependencia.value;
    const idRegimenLaboral = cboRegimenLaboral.value;
    const idCondicionLaboral = cboCondicionLaboral.value;
    const idEstadoEmpleado = cboEstadoEmpleados.value;
    const idEstadoLegajo = cboEstadoLegajos.value;
    const datosPersonales = txtDatosPersonales.value;

    let desde;
    let hasta;
    if(filtradoPorPeriodo) {
        if(modoPeriodo == PERIODO_POR_ANIO) {
            if(mes > 0) {
                desde = `${anio}-${mes}-1`;
                let fecha = new Date(desde);
                fecha.setMonth(fecha.getMonth() + 1);
                fecha.setDate(fecha.getDate() - 1);
                hasta = fecha;
            } else {
                desde = `${anio}-1-1`;
                let fecha = new Date(desde);
                fecha.setYear(fecha.getFullYear() + 1);
                fecha.setDate(fecha.getDate() - 1);
                hasta = fecha;
            }

            const dias = hasta.getDate();
            const meses = hasta.getMonth() + 1;
            const anios = hasta.getFullYear();
            hasta = `${anios}-${meses}-${dias}`;
        } else {
            desde = dchDesde.value;
            hasta = dchHasta.value;
            if(!desde)
                alert("Ingrese Rango Desde");
            else if(!hasta)
                alert("Ingrese Rango Hasta");
        }
    }

    if(desde)
        desde = formatearFecha(desde);
    if(hasta)
        hasta = formatearFecha(hasta);

    return JSON.stringify({
        filtradoPorPeriodo, modoPeriodo, desde, hasta, idTipoSede, idDependencia,
        idRegimenLaboral, idCondicionLaboral, idEstadoEmpleado, idEstadoLegajo,
        datosPersonales, paginaActual
    });
}

function formatearFecha(parametro) {
    let arr = parametro.split('-');
    let anios = parseInt(arr[0]);
    let meses = parseInt(arr[1]);
    let dias = parseInt(arr[2]);

    if(meses < 10)
        meses = '0' + meses;

    if(dias < 10)
        dias = '0' + dias;
    return `${anios}-${meses}-${dias}`;
}

function cargarDatosEnLaTabla(paginaActual, contador, lista) {
    const verCvPrefijo = 'ver-cv-';
    const verFilePrefijo = 'ver-file-';
    let filas = '';
    const ids = [];
    lista.forEach((x, indice) => {
        const idEmpleado = x.idEmpleado;
        const idEnlaceVerCv = `${verCvPrefijo}${idEmpleado}`;
        const idEnlaceVerFile = `${verFilePrefijo}${idEmpleado}`;
        ids.push({idEmpleado, idEmpleado});
        filas += `
            <tr>
                <th scope="row" class="nowrap">${indice + 1 + (paginaActual * FILAS_POR_PAGINA)}</th>
                <td>
                    <label class="nowrap" style="width: 220px;">${x.nombres}</label>
                </td>
                <td>
                    <label class="nowrap" style="width: 80px;">${x.numeroIdentidad}</label>
                </td>
                <td>
                    <label class="nowrap negrita medio" style="width: 200px; font-size: 13px;">${x.cargo}</label>
                </td>
                <td>
                    <label class="nowrap" style="width: 110px;">${x.dependencia}</label>
                </td>
                <td>
                    <label class="nowrap centrar" style="width: 90px;">${x.fechaIngreso}</label>
                </td>
                <td>
                    <label class="nowrap" style="width: 140px;">${x.tipoIngreso}</label>
                </td>
                <td>
                    <label class="nowrap" style="width: 90px;">${x.regimenLaboral}</label>
                </td>
                <td>
                    <label class="nowrap" style="width: 120px;">${x.condicionLaboral}</label>
                </td>
                <td>
                    <a id="${idEnlaceVerCv}" href="javascript:void(0)"
                        style="cursor: pointer;">
                        <span class="fa fa-search"></span>
                    </a>
                </td>
                <td style="min-width: 48px;">
                    <a id="${idEnlaceVerFile}" href="javascript:void(0)"
                        style="cursor: pointer;">
                        <span class="fa fa-book"></span>
                    </a>
                </td>
                <td>
                    <label class="nowrap centrar" style="width: 80px;">${x.estadoLegajo}</label>
                </td>
            </tr>
        `;
    });

    tblLegajos.innerHTML = filas;

    ids.forEach(x => {
        var idEnlaceVerCv = `${verCvPrefijo}${x.idEmpleado}`;
        var idEnlaceVerFile = `${verFilePrefijo}${x.idEmpleado}`;

        document.getElementById(idEnlaceVerCv).addEventListener('click', event => {
            event.preventDefault();
            abrirModalCv(x.idEmpleado);
        });
        
        document.getElementById(idEnlaceVerFile).addEventListener('click', event => {
            event.preventDefault();
            abrirModalAdministrador(x.idEmpleado);
        });
    });
}

function abrirModalCv(idEmpleado) {
    alert('¡Proximamente!');
}

function abrirModalAdministrador(idEmpleado) {
    fetch(VER_FILE_URI + idEmpleado, {method: POST_METHOD, headers: HEADER_APPLICATION_JSON})
    .then(response => convertirEnJson(response))
    .then(data => {
        llenarDatosModalAdministrador(idEmpleado, data);
        new bootstrap.Modal(document.getElementById('modal-legajo')).show();
    }).catch(error => {
        console.error('Error:', error);
    });
}