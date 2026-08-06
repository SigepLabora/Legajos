import { convertirEnJson, catchError, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD, PUT_METHOD } from '/js/utilitarios/api.js';
import { noTieneDatos } from '/js/utilitarios/string.js';
import { listarContenidos } from '../script.js';

const URI_BASE = '/api/configuracion_legajo/contenidos';
const BUSQUEDA_URI = `${URI_BASE}/{id}`;
const REGISTRO_URI = `${URI_BASE}`;
const EDICION_URI = `${URI_BASE}/{id}`;

let modal;
let filaPadre;
let seccionLegajo;
let txtId;
let txtDescripcion;
let txtAbreviatura;
let txtObservaciones;
let txtNumeracion;
let cboObligatorio;
let cboEstado;
let btnContenido;

export const nuevoContenido = (padre, idSeccionLegajo) => {
    filaPadre = padre;
    seccionLegajo = idSeccionLegajo;
    inicializar();
    modal.show();
}

export const editarContenido = (padre, idSeccionLegajo, id) => {
    filaPadre = padre;
    seccionLegajo = idSeccionLegajo;
    inicializar();
    cargar(id);
    modal.show();
}

function inicializar() {
    modal = new bootstrap.Modal(document.getElementById('modal-contenido'));
    txtId = document.getElementById('txtId');
    txtDescripcion = document.getElementById('txtContenidoDescripcion');
    txtAbreviatura = document.getElementById('txtContenidoAbreviatura');
    txtObservaciones = document.getElementById('txtContenidoObservaciones');
    txtNumeracion = document.getElementById('txtContenidoNumeracion');
    cboObligatorio = document.getElementById('cboContenidoObligatorio');
    cboEstado = document.getElementById('cboContenidoEstado');
    btnContenido = document.getElementById('btnContenido');

    txtId.value = 0;
    txtDescripcion.value = '';
    txtAbreviatura.value = '';
    txtObservaciones.value = '';
    txtNumeracion.value = '';
    cboEstado.selectedIndex = 0;
    cboObligatorio.selectedIndex = 0;

    btnContenido.removeEventListener('click', guardar);
    btnContenido.addEventListener('click', guardar);
}

function guardar(e) {
    e.preventDefault();

    if(hayErrores())
        return;

    const descripcion = getDescripcion();
    const abreviatura = getAbreviatura();
    const observaciones = getObservaciones();
    const numeracion = getNumeracion();
    const estado = getEstado();
    const obligatorio = isObligatorio();

    apiGuardado({seccionLegajo, descripcion, abreviatura,
        observaciones, numeracion, estado, obligatorio});
}

function hayErrores() {
    const descripcion = getDescripcion();
    const abreviatura = getAbreviatura();
    const observaciones = getObservaciones();
    const numeracion = getNumeracion();
    const estado = getEstado();

    if(noTieneDatos(descripcion))
        alert('Ingrese descripción');
    else if(noTieneDatos(abreviatura))
        alert('Ingrese abreviatura');
    else if(noTieneDatos(observaciones))
        alert('Ingrese observaciones');
    else if(noTieneDatos(numeracion))
        alert('Ingrese numeracion');
    else if(noTieneDatos(estado))
        alert('Seleccione estado');
    else
        return false;
    return true;
}

function getDescripcion() {
    return txtDescripcion.value;
}

function getAbreviatura() {
    return txtAbreviatura.value;
}

function getObservaciones() {
    return txtObservaciones.value;
}

function getNumeracion() {
    return txtNumeracion.value;
}

function isObligatorio() {
    return cboObligatorio.value;
}

function getEstado() {
    return cboEstado.value;
}

async function cargar(id) {
    const opciones = {method: GET_METHOD, headers: HEADER_APPLICATION_JSON};
    const rs = await fetch(BUSQUEDA_URI.replace("{id}", id), opciones);
    if(rs.status === 200) {
        const x = await rs.json();
        txtId.value = x.id;
        txtDescripcion.value = x.descripcion;
        txtAbreviatura.value = x.abreviatura;
        txtObservaciones.value = x.observaciones;
        txtNumeracion.value = x.numeracion;
        cboEstado.value = x.estado;
    } else
        alert('Ocurrió un error');
}

async function apiGuardado(datos) {
    const id = txtId.value;
    var editar = id > 0;

    const opciones = {headers: HEADER_APPLICATION_JSON};
    let uri;

    if(editar) {
        opciones.method = PUT_METHOD;
        uri = EDICION_URI.replace("{id}", id);
    } else {
        opciones.method = POST_METHOD;
        uri = REGISTRO_URI;
    }

    opciones.body = JSON.stringify(datos);

    const rs = await fetch(uri, opciones)
    let operacion;
    if(editar && rs.status === 200) {
        await rs.json();
        operacion = 'Editado';
    } else if(!editar && rs.status === 201) {
        await rs.json();
        operacion = 'Registrado';
    } else {
        alert('Ocurrió un error');
        return;
    }

    listarContenidos(filaPadre);
    listarContenidos(filaPadre);
    modal.hide();
    alert(`¡${operacion} satisfactoriamente!`);
}