import { convertirEnJson, HEADER_APPLICATION_JSON, GET_METHOD,
    POST_METHOD, DELETE_METHOD } from '/js/utilitarios/api.js';
import { nuevoLegajo, editarLegajo } from './modal_creacion.js';

const URI_BASE = '/api/administrador_legajo';
const URI_LEGAJO = '/api/legajo/';
const VER_SECCION_URI = `${URI_BASE}/ver-seccion/`;
const PDF_URI = `${URI_BASE}/pdf`;
const FOTO_JPG_URI = '/api/foto/jpg';
let idEmpleado;
let MAPA_PERIODOS;
let seccion;

export const llenarDatosModalAdministrador = (idEmpleado, data) => {
    globalThis.idEmpleado = idEmpleado;
    const ids = [];
    if(data.secciones) {
        let indices = '';
        data.secciones.forEach((datos, indice)=> {
            const id = `pnl-indice-legajo-${indice}`;
            ids.push({id, datos});
            indices +=
                `<div id="${id}" class="indice-legajo">
                    <label style="display: block">Sección ${datos.numeracion}</label>
                    <label style="display: block">${datos.abreviatura}</label>
                </div>`;
        });

        document.getElementById('panel-indices').innerHTML = indices;
    }

    document.getElementById('foto-empleado').src = `${FOTO_JPG_URI}?ruta=${data.dni}.jpg`;
    document.getElementById('nombres').textContent = data.nombres;
    document.getElementById('dni').textContent = data.dni;

    const periodoLaboral = document.getElementById('periodo-laboral');
    periodoLaboral.innerHTML = "";

    periodoLaboral.removeEventListener("change", eventoOpcion);
    periodoLaboral.addEventListener("change", eventoOpcion);

    globalThis.MAPA_PERIODOS = new Map();
    if(data.periodosLaborales) {
        data.periodosLaborales.forEach((x, i) => {
            if(i == 0)
                cargarDatosPersonales(x);

            const opcion = document.createElement("option");
            opcion.value = x.id;
            opcion.textContent = formatearPeriodo(x);

            periodoLaboral.appendChild(opcion);
            globalThis.MAPA_PERIODOS.set(opcion.value, x);
        });
    }

    ids.forEach(x => document.getElementById(x.id)
    /*          */.addEventListener("click", () => seleccionarSeccion(x.datos)))

    globalThis.seccion = null;
}

function eventoOpcion() {
    const id = getIdAlta();
    const data = globalThis.MAPA_PERIODOS.get(id);
    cargarDatosPersonales(data);
    seleccionarSeccion(globalThis.seccion);
}

function formatearPeriodo(x) {
    let fechaCese;
    if(x.fechaDeCese == null)
        fechaCese = 'Actualidad';
    else
        fechaCese = x.fechaDeCese;
    return x.fechaDeIngreso + ' - ' + fechaCese;
}

function cargarDatosPersonales(data) {
    const laboral = data.regimenLaboral + ' - ' + data.condicionLaboral;

    document.getElementById('cargo').textContent = data.cargo;
    document.getElementById('tipo-de-ingreso').textContent = data.tipoDeIngreso;
    document.getElementById('regimen-laboral').textContent = laboral;
    document.getElementById('dependencia').textContent = data.dependencia;

    document.getElementById('seccion-titulo').innerHTML = 'Ninguna sección fue seleccionada';
    document.getElementById('seccion-observaciones').innerHTML = 'Elija una para ver el contenido';
    document.getElementById('contenido-por-seccion').innerHTML = '';
    document.getElementById('visor-pdf').removeAttribute('src');
}

function getIdAlta() {
    const seleccion = document.getElementById('periodo-laboral');
    return seleccion.options[seleccion.selectedIndex].value;
}

export const seleccionarSeccion = (seccion) => {
    globalThis.seccion = seccion;
    document.getElementById('seccion-titulo').innerHTML = 'Sección ' + seccion.numeracion;
    document.getElementById('seccion-observaciones').innerHTML = seccion.observaciones;

    fetch(
        VER_SECCION_URI + seccion.id + "?idAlta=" + getIdAlta(),
        {method: POST_METHOD, headers: HEADER_APPLICATION_JSON}
    ).then(respuesta => convertirEnJson(respuesta))
    .then(respuesta => llenarContenidoPorSeccion(seccion, respuesta))
    .catch((error) => console.error('Error:', error));
}

function llenarContenidoPorSeccion(seccion, data) {
    const prefijoContenidoNuevo = 'modal-legajo-contenido-nuevo-';
    const prefijoEditarLegajo = 'modal-legajo-editar-'
    const prefijoEliminarLegajo = 'modal-legajo-eliminar-'
    const contenido = document.getElementById('contenido-por-seccion');
    if(!data ||data.length <= 0) {
        contenido.innerHTML = `
            <tr style="background: lightgray;">
                <td class="centrar" colspan="6">
                    <label>No hay contenido</label>
                </td>
            </tr>
        `;
        return;
    }

    let cuerpo = '';
    const contenidos = [];
    const legajos = [];
    data.forEach((x, indiceX) => {
        const id = x.id;
        const contenido = x;
        contenidos.push({id, contenido});

        cuerpo += `
            <tr style="background: lightgray;">
                <td class="centrar" style="min-width: 40px; max-width: 40px;">
                    <label>` + x.numeracion + `</label>
                </td>
                <td class="centrar" style="min-width: 53px; max-width: 53px;">
                    <span class="fa fa-arrow-up" style="color: black;"></span>
                </td>
                <td><label class="nowrap" style="min-width: 280px; max-width: 280px;">` + x.descripcion + `</label></td>
                <td style="min-width: 80px; max-width: 80px;" class="centrar">
                    <a id="${prefijoContenidoNuevo}${id}" href="javascript:void(0)"
                        style="color: blue; cursor: pointer;">
                        <span class="fa fa-plus"></span>
                    </a>
                </td>
                <td style="min-width: 105px; max-width: 105px;"></td>
                <td style="min-width: 80px; max-width: 80px;"></td>
            </tr>
        `;

        if(x.legajos) {
            x.legajos.forEach((legajo, indiceY) => {
                legajo.contenido = contenido;
                const id = `lblPdf-${indiceX}-${indiceY}`;
                legajos.push({id, legajo});
            
                cuerpo += `
                <tr>
                    <td style="min-width: 40px; max-width: 40px;"></td>
                    <td style="min-width: 53px; max-width: 53px;">
                        <a id="${prefijoEditarLegajo}${legajo.id}"
                            href="javascript:void(0)"
                            style="text-decoration: none;">
                            <span class="fa fa-pencil-square-o" style="color: blue;"></span>
                        </a>
                        <a id="${prefijoEliminarLegajo}${legajo.id}"
                            href="javascript:void(0)"
                            style="text-decoration: none;">
                            <span class="fa fa-times" style="color: red;"></span>
                        </a>
                    </td>
                    <td style="min-width: 280px; max-width: 280px;">
                        <a id="${id}" href="javascript:void(0)"
                            style="color: blue; text-decoration: none;">`
                                + legajo.nombreArchivo +
                        `</a>
                    </td>
                    <td style="min-width: 80px; max-width: 80px;" class="centrar">
                        <label>` + (legajo.fechaCreacion == null ? '-' : legajo.fechaCreacion) + `</label>
                    </td>
                    <td style="min-width: 105px; max-width: 105px;" class="centrar">
                        <label>` + legajo.tipoDocumento.abreviatura + `</label>
                    </td>
                    <td style="min-width: 80px; max-width: 80px;" class="centrar">
                        <label>` + (legajo.fechaEdicion == null ? '-' : legajo.fechaEdicion) + `</label>
                    </td>
                </tr>
                `;
            });
        }
    });

    contenido.innerHTML = cuerpo;

    const idEmpleado = globalThis.idEmpleado;

    contenidos.forEach(x => {
        const id = `${prefijoContenidoNuevo}${x.id}`;
        const componente = document.getElementById(id);
        componente.addEventListener("click", () => {
            nuevoLegajo(getIdAlta(), seccion, x.contenido);
        });
    });

    legajos.forEach(x => {
        const idLegajoPdf = x.id;
        const idLegajo = x.legajo.id;
        const idEditar = `${prefijoEditarLegajo}${idLegajo}`;
        const idEliminar = `${prefijoEliminarLegajo}${idLegajo}`;
        const contenido = x.legajo.contenido;
        
        document.getElementById(idLegajoPdf)
            .addEventListener("click", () => cargarPdf(x.legajo))

        document.getElementById(idEditar)
            .addEventListener("click", () => editarLegajo(x.legajo, getIdAlta(), seccion, contenido));

        document.getElementById(idEliminar)
            .addEventListener("click", () => eliminarLegajoPorId(seccion, idLegajo));
    });
}

function eliminarLegajoPorId(seccion, idLegajo) {
    var rpta = confirm("¿Desea eliminar permanentemente este registro?");
    if(rpta) {
        fetch(URI_LEGAJO + idLegajo, {
            method: DELETE_METHOD,
            headers: HEADER_APPLICATION_JSON
        }).then(respuesta => seleccionarSeccion(seccion))
        .catch((error) => console.error('Error:', error));
    }
}

async function cargarPdf(legajo) {
    const {numeroIdentidad, nombreArchivo, rutaArchivo} = legajo;
    const visorPdf = document.getElementById('visor-pdf');
    const url = PDF_URI + `?numeroIdentidad=${numeroIdentidad}&nombreArchivo=${nombreArchivo}&rutaArchivo=${rutaArchivo}`;
    const response = await fetch(url, {method: GET_METHOD, headers: HEADER_APPLICATION_JSON});

    if(response.ok) {
        const blob = await response.blob();
        const img = URL.createObjectURL(blob);
        visorPdf.setAttribute('src', img);
    } else if(response.status == 404) {
        visorPdf.removeAttribute('src')
        alert("¡Documento no fue encontrado!");
    } else {
        console.log(response);
        visorPdf.removeAttribute('src')
        alert("¡Ocurrió un error! ¡Contáctese con un administrador!");
    }
}