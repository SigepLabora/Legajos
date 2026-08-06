import { convertirEnJson, HEADER_APPLICATION_JSON, GET_METHOD,
 POST_METHOD, PATCH_METHOD } from '/js/utilitarios/api.js';
import { seleccionarSeccion } from './modal_administrador.js';
import { noTieneDatos } from '/js/utilitarios/string.js';

const URI_BASE = '/api/legajo';
const PDF_URI = `${URI_BASE}/pdf`;
const FOTO_JPG_URI = '/api/foto/jpg';

const modalPadre = document.getElementById('modal-legajo');
const modalActual = document.getElementById('modal-legajo-creacion');
const modal = new bootstrap.Modal(document.getElementById('modal-legajo-creacion'));
const txtSeccion = document.getElementById('modal-legajo-creacion-seccion');
const txtContenido = document.getElementById('modal-legajo-creacion-contenido');
const txtDescripcion = document.getElementById('modal-legajo-creacion-descripcion');
const dchFecha = document.getElementById('modal-legajo-creacion-fecha');
const fileSustento = document.getElementById('modal-legajo-creacion-archivo');
const btnGuardar = document.getElementById('modal-legajo-creacion-guardar');
const bgTipoDocumento = document.getElementsByName('modal-legajo-creacion-tipo-documento');

let legajo;
let editar;
let idAlta;
let seccion;
let contenido;

export const editarLegajo = (legajo, idAlta, seccion, contenido) => {
    nuevoLegajo(idAlta, seccion, contenido);
    globalThis.legajo = legajo;
    globalThis.editar = true;

    let partes;
    let fechaArchivo;

    if(legajo.fechaArchivo) {
        partes = legajo.fechaArchivo.split("/");
        fechaArchivo = `${partes[2]}-${partes[1]}-${partes[0]}`;
    }

    txtDescripcion.value = legajo.nombreArchivo;
    dchFecha.value = fechaArchivo;
    fileSustento.value = '';
    for(const radio of bgTipoDocumento)
        if(radio.value == legajo.tipoDocumento.id)
            radio.checked = true;
}

export const nuevoLegajo = (idAlta, seccion, contenido) => {
    globalThis.editar = false;
    globalThis.idAlta = idAlta;
    globalThis.seccion = seccion;
    globalThis.contenido = contenido;

    txtSeccion.value = seccion.descripcion;
    txtContenido.value = contenido.descripcion;
    txtDescripcion.value = '';
    dchFecha.value = '';
    fileSustento.value = '';
    for(const radio of bgTipoDocumento)
        radio.checked = false;

    btnGuardar.removeEventListener("click", guardar);
    btnGuardar.addEventListener("click", guardar);

    modalActual.removeEventListener("hidden.bs.modal", quitarFoco);
    modalActual.addEventListener('hidden.bs.modal', quitarFoco);

    modalPadre.removeAttribute('aria-hidden');
    modalActual.setAttribute('aria-hidden', 'true');
    modal.show();
}

function quitarFoco() {
    modalActual.removeAttribute('aria-hidden');
    modalPadre.setAttribute('aria-hidden', 'true');
}

function esInvalido() {
    if(noTieneDatos(txtDescripcion.value))
        alert('Ingrese descripción');
    else if(!dchFecha.value)
        alert('Ingrese fecha');
    else if(!fileSustento || !fileSustento.files[0])
        alert('Seleccione un archivo pdf');
    else if(fileSustento.files[0].type != 'application/pdf')
        alert('No ha seleccionado un archivo pdf');
    else if(!getIdTipoDocumento())
        alert("Seleccione tipo de documento");
    else
        return false;
    return true;
}

function getIdTipoDocumento() {
    for(const radio of bgTipoDocumento)
        if(radio.checked)
            return radio.value;
    return undefined;
}

function guardar() {
    if(esInvalido())
        return;

    const idContenido = globalThis.contenido.id;
    const idAlta = globalThis.idAlta;
    const descripcion = txtDescripcion.value;
    const fechaArchivo = dchFecha.value;
    const archivo = fileSustento.files[0]
    const idTipoDocumento = getIdTipoDocumento();

    const body = {
        idContenido,
        idAlta,
        descripcion,
        fechaArchivo,
        archivo,
        idTipoDocumento
    };

    const formData = new FormData();
    for(const key in body)
        if(body.hasOwnProperty(key))
            formData.append(key, body[key]);

    const parametros = {body: formData};
    let uri = URI_BASE;
    if(globalThis.editar) {
        parametros.method = PATCH_METHOD;
        uri += '/' + globalThis.legajo.id;
    } else
        parametros.method = POST_METHOD;

    fetch(uri, parametros)
    .then(respuesta => convertirEnJson(respuesta))
    .then(respuesta => {
        seleccionarSeccion(globalThis.seccion);
        modal.hide();
    }).catch((error) => {
        console.error('Error:', error)
        alert('Ocurrió un error');
    });
}