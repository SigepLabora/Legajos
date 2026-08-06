import { convertirEnJson, catchError, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD, PUT_METHOD } from '/js/utilitarios/api.js';
import { noTieneDatos } from '/js/utilitarios/string.js';
import { listarTipos } from '../script.js';

const URI_BASE = '/api/configuracion_legajo/tipos';
const BUSQUEDA_URI = `${URI_BASE}/{id}`;
const REGISTRO_URI = `${URI_BASE}`;
const EDICION_URI = `${URI_BASE}/{id}`;

let modal;
let txtId;
let txtDescripcion;
let txtAbreviatura;
let cboEstado;
let btnTipo;

export const nuevoTipo = () => {
    inicializar();
    modal.show();
}

export const editarTipo = (id) => {
    inicializar();
    cargar(id);
    modal.show();
}

function inicializar() {
    modal = new bootstrap.Modal(document.getElementById('modal-tipo'));
    txtId = document.getElementById('txtId');
    txtDescripcion = document.getElementById('txtTipoDescripcion');
    txtAbreviatura = document.getElementById('txtTipoAbreviatura');
    cboEstado = document.getElementById('cboTipoEstado');
    btnTipo = document.getElementById('btnTipo');

    txtId.value = 0;
    txtDescripcion.value = '';
    txtAbreviatura.value = '';
    cboEstado.selectedIndex = 0;

    btnTipo.removeEventListener('click', guardar);
    btnTipo.addEventListener('click', guardar);
}

function guardar(e) {
    e.preventDefault();

    if(hayErrores())
        return;

    const descripcion = getDescripcion();
    const abreviatura = getAbreviatura();
    const estado = getEstado();

    apiGuardado({descripcion, abreviatura, estado});
}

function hayErrores() {
    const descripcion = getDescripcion();
    const abreviatura = getAbreviatura();
    const estado = getEstado();

    if(noTieneDatos(descripcion))
        alert('Ingrese descripción');
    else if(noTieneDatos(abreviatura))
        alert('Ingrese abreviatura');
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

    listarTipos();
    modal.hide();
    alert(`¡${operacion} satisfactoriamente!`);
}