import { convertirEnJson, catchError, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD } from '/js/utilitarios/api.js';

import { listar } from '../script.js';

const URI_BASE = '/api/interfaces_legajo';
const GUARDAR_URI = URI_BASE;
const TIPOS_LEGAJOS_URI = URI_BASE + '/tipos';
const SECCIONES_LEGAJOS_URI = URI_BASE + '/secciones';
const CONTENIDOS_LEGAJOS_URI = URI_BASE + '/contenidos';
const INTERFACES_LEGAJOS_URI = URI_BASE + '/tablas';
const cboTipo = document.getElementById('cboTipo');
const cboSeccion = document.getElementById('cboSeccion');
const cboContenido = document.getElementById('cboContenido');
const cboInterfaz = document.getElementById('cboInterfaz');
const btnGuardar = document.getElementById('btnGuardar');
const itemGenerico = {"id": 0, "abreviatura": "[Seleccione]"};
let modal;

export const nuevaInterfaz = (modal) => {
    globalThis.modal = new bootstrap.Modal(modal)
    globalThis.modal.show();
    listarCombos();
}

export const editarInterfaz = (modal, x) => {
    globalThis.modal = new bootstrap.Modal(modal)
    globalThis.modal.show();
    listarCombos(x);
}

async function listarCombos(data) {
    cboTipo.innerHTML = '';
    cboSeccion.innerHTML = '';
    cboContenido.innerHTML = '';
    cboInterfaz.innerHTML = '';

    cboTipo.removeEventListener('change', eventoCboTipo);
    cboSeccion.removeEventListener('change', eventoCboSeccion);

    await listarInterfaces();
    await listarTipo(data);

    if(data) {
        var idTipo = data.tipo.id;
        var idSeccion = data.seccion.id;
        var idContenido = data.contenido.id;

        cboTipo.value = idTipo.toString();

        await listarSeccion(idTipo);
        cboSeccion.value = idSeccion.toString();

        await listarContenido(idSeccion);
        cboContenido.value = idContenido.toString();

        const opcion = Array.from(cboInterfaz.options)
            .find(x => x.text === data.interfaz);
        if(opcion)
            cboInterfaz.value = opcion.value;
    } else {
        await listarSeccion(await getIdTipo());
        await listarContenido(await getIdSeccion());
    }

    cboTipo.addEventListener('change', eventoCboTipo);
    cboSeccion.addEventListener('change', eventoCboSeccion);
    btnGuardar.addEventListener('click', eventoBtnGuardar);
}

function eventoCboTipo() {
    listarSeccion(getIdTipo());
    listarContenido(getIdSeccion());
}

function eventoCboSeccion() {
    cboContenido.innerHTML = '';
    listarContenido(getIdSeccion());
}

function eventoBtnGuardar(e) {
    e.preventDefault();

    if(esInvalido())
        return;
    guardar();
}

async function listarInterfaces() {
    cboInterfaz.appendChild(getOpcionSeleccion());

    try {
        var response = await fetch(INTERFACES_LEGAJOS_URI,
            {method: GET_METHOD, headers: HEADER_APPLICATION_JSON})

        if(response.ok) {
            var datos = await response.json();
            datos.forEach(x => {
                const opcion = document.createElement('option');
                opcion.value = x.id;
                opcion.text = x.abreviatura;
                cboInterfaz.appendChild(opcion);
            })
        } else
            throw new Error(response);
    } catch(error) {
        catchError(error);
    }
}

async function listarTipo() {
    cboTipo.innerHTML
    cboSeccion.innerHTML = '';
    cboContenido.innerHTML = '';

    try{
        var response = await fetch(TIPOS_LEGAJOS_URI,
            {method: GET_METHOD,headers: HEADER_APPLICATION_JSON});
        if(response.ok) {
            var datos = await response.json();
            if(datos && datos.length > 0) {
                datos.forEach(x => {
                    const opcion = document.createElement('option');
                    opcion.value = x.id;
                    opcion.text = x.abreviatura;
                    cboTipo.appendChild(opcion);
                })
            }
        } else
            throw new Error(response);
    } catch(error) {
        catchError(error);
    }
}

async function listarSeccion(idTipo) {
    cboSeccion.innerHTML = '';
    cboContenido.innerHTML = '';
    cboSeccion.appendChild(getOpcionSeleccion());

    try{
        var response = await fetch(SECCIONES_LEGAJOS_URI + `/${idTipo}`,
            {method: GET_METHOD,headers: HEADER_APPLICATION_JSON});
        if(response.ok) {
            var datos = await response.json();
            if(datos && datos.length > 0) {
                datos.forEach(x => {
                    const opcion = document.createElement('option');
                    opcion.value = x.id;
                    opcion.text = x.abreviatura;
                    cboSeccion.appendChild(opcion);
                })
            }
        } else
            throw new Error(response);
    } catch(error) {
        catchError(error);
    }
}

async function listarContenido(idSeccion) {
    cboContenido.appendChild(getOpcionSeleccion());

    try{
        var response = await fetch(CONTENIDOS_LEGAJOS_URI + `/${idSeccion}`,
            {method: GET_METHOD,headers: HEADER_APPLICATION_JSON});
        if(response.ok) {
            var datos = await response.json();
            if(datos && datos.length > 0)
                datos.forEach(x => {
                    const opcion = document.createElement('option');
                    opcion.value = x.id;
                    opcion.text = x.abreviatura;
                    cboContenido.appendChild(opcion);
                })
        } else
            throw new Error(response);
    } catch(error) {
        catchError(error);
        alert('¡Ocurrió un error!');
    }
}

async function guardar() {
    const body = getModelo();
    try {
        var response = await fetch(GUARDAR_URI, {
            method: POST_METHOD,
            headers: HEADER_APPLICATION_JSON,
            body: JSON.stringify(body)
        });

        if(response.ok) {
            listar();
            globalThis.modal.hide();
            alert('Guardado');
        } else {
            const body = await response.json();
            if(body && body.error)
                alert(body.error);
            else
                throw new Error(response);
        }
    } catch(error) {
        catchError(error);
    }
}

function esInvalido() {
    if(!getIdTipo() || getIdTipo() <= 0)
        alert('Seleccione Tipo del Legajo');
    else if(!getIdSeccion() || getIdSeccion() <= 0)
        alert('Seleccione Sección del Legajo');
    else if(!getIdContenido() || getIdContenido() <= 0)
        alert('Seleccione Contenido del Legajo');
    else if(!getIdInterfaz() || getIdInterfaz() <= 0)
        alert('Seleccione Interfaz');
    else
        return false;
    return true;
}

function getModelo() {
    return {
        "id": getIdContenido(),
        "interfaz": getIdInterfaz()
    };
}

function getOpcionSeleccion() {
    const opcion = document.createElement('option');
    opcion.value = itemGenerico.id;
    opcion.text = itemGenerico.abreviatura;
    return opcion;
}

function getIdTipo() {
    return cboTipo.options[cboTipo.selectedIndex].value;
}

function getIdSeccion() {
    return cboSeccion.options[cboSeccion.selectedIndex].value;
}

function getIdContenido() {
    return cboContenido.options[cboContenido.selectedIndex].value;
}

function getIdInterfaz() {
    return cboInterfaz.options[cboInterfaz.selectedIndex].text;
}