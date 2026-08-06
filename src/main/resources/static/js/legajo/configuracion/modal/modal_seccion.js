import { convertirEnJson, catchError, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD, PUT_METHOD } from '/js/utilitarios/api.js';
import { noTieneDatos } from '/js/utilitarios/string.js';
import { listarSecciones } from '../script.js';

const URI_BASE = '/api/configuracion_legajo/secciones';
const BUSQUEDA_URI = `${URI_BASE}/{id}`;
const REGISTRO_URI = `${URI_BASE}`;
const EDICION_URI = `${URI_BASE}/{id}`;

let modal;
let filaPadre;
let tipoLegajo;
let txtId;
let txtDescripcion;
let txtAbreviatura;
let txtObservaciones;
let txtNumeracion;
let cboEstado;
let btnSeccion;

export const nuevaSeccion = (padre, idTipoLegajo) => {
    filaPadre = padre;
    tipoLegajo = idTipoLegajo;
    inicializar();
    modal.show();
}

export const editarSeccion = (padre, idTipoLegajo, id) => {
    filaPadre = padre;
    tipoLegajo = idTipoLegajo;
    inicializar();
    cargar(id);
    modal.show();
}

function inicializar() {
    modal = new bootstrap.Modal(document.getElementById('modal-seccion'));
    txtId = document.getElementById('txtId');
    txtDescripcion = document.getElementById('txtSeccionDescripcion');
    txtAbreviatura = document.getElementById('txtSeccionAbreviatura');
    txtObservaciones = document.getElementById('txtSeccionObservaciones');
    txtNumeracion = document.getElementById('txtSeccionNumeracion');
    cboEstado = document.getElementById('cboSeccionEstado');
    btnSeccion = document.getElementById('btnSeccion');

    txtId.value = 0;
    txtDescripcion.value = '';
    txtAbreviatura.value = '';
    txtObservaciones.value = '';
    txtNumeracion.value = '';
    cboEstado.selectedIndex = 0;

    btnSeccion.removeEventListener('click', guardar);
    btnSeccion.addEventListener('click', guardar);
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

    apiGuardado({tipoLegajo, descripcion, abreviatura,
        observaciones, numeracion, estado});
}

function hayErrores() {
    const descripcion = getDescripcion();
    const abreviatura = getAbreviatura();
    const observaciones = getObservaciones();
    const numeracion = getNumeracion();
    const estado = getEstado();
    const regexNumero = /^[1-9]\d*$/;

    if(noTieneDatos(descripcion))
        alert('Ingrese descripción');
    else if(noTieneDatos(abreviatura))
        alert('Ingrese abreviatura');
    else if(noTieneDatos(observaciones))
        alert('Ingrese observaciones');
    else if(noTieneDatos(numeracion))
        alert('Ingrese numeracion');
    else if(!regexNumero.test(numeracion))
        alert('Ingrese numeracion (solo números enteros)');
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

    listarSecciones(filaPadre);
    listarSecciones(filaPadre);
    modal.hide();
    alert(`¡${operacion} satisfactoriamente!`);
}