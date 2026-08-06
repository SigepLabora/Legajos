import { convertirEnJson, catchError, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD, DELETE_METHOD } from '/js/utilitarios/api.js';
 import { nuevoTipo, editarTipo } from './modal/modal_tipo.js';
 import { nuevaSeccion, editarSeccion } from './modal/modal_seccion.js';
 import { nuevoContenido, editarContenido } from './modal/modal_contenido.js';

const URI_BASE = '/api/configuracion_legajo';
const LISTADO_TIPOS_URI = `${URI_BASE}/tipos`;
const ELIMINACION_TIPOS_URI = `${URI_BASE}/tipos/{id}`;
const LISTADO_SECCIONES_URI = `${URI_BASE}/tipos/{id}/secciones`;
const ELIMINACION_SECCIONES_URI = `${URI_BASE}/secciones/{id}`;
const LISTADO_CONTENIDOS_URI = `${URI_BASE}/secciones/{id}/contenidos`;
const ELIMINACION_CONTENIDOS_URI = `${URI_BASE}/contenidos/{id}`;
const btnNuevoTipo = document.getElementById('btnNuevoTipo');

let tbl;

window.addEventListener("load", inicializar);

function inicializar() {
    const elemento = document.getElementById('tbl');
    tbl = elemento.querySelector("tbody");
    if (!tbl || tbl == null) {
        tbl = document.createElement("tbody");
        elemento.appendChild(tbl);
    }

    listarTipos();
    btnNuevoTipo.addEventListener('click', eventoNuevoTipo);
}

function eventoNuevoTipo() {
    nuevoTipo();
}

function eventoEditarTipo() {
    const tr = this.closest("tr");
    const id = tr.getAttribute("data-id");
    editarTipo(id);
}

async function eventoNuevaSeccion(e) {
    const tr = this.closest("tr");
    const filaPadre = tr.previousElementSibling;
    const idTipoLegajo = this.getAttribute("data-id");
    nuevaSeccion(filaPadre, idTipoLegajo);
}

function eventoEditarSeccion() {
    const div = this.closest("div");

    const filaHija = div.closest("tr");
    const filaPadre = filaHija.previousElementSibling;

    const boton =  div.querySelector('input[type="button"]');
    const idTipoLegajo = boton.getAttribute("data-id");

    const tr = this.closest("tr");
    const id = tr.getAttribute("data-id");
    editarSeccion(filaPadre, idTipoLegajo, id);
}

async function eventoNuevoContenido(e) {
    const tr = this.closest("tr");
    const filaPadre = tr.previousElementSibling;
    const idSeccionLegajo = filaPadre.getAttribute("data-id");
    nuevoContenido(filaPadre, idSeccionLegajo);
}

function eventoEditarContenido() {
    const div = this.closest("div");

    const filaHija = div.closest("tr");
    const filaPadre = filaHija.previousElementSibling;

    const idSeccionLegajo = filaPadre.getAttribute("data-id");

    const tr = this.closest("tr");
    const id = tr.getAttribute("data-id");
    editarContenido(filaPadre, idSeccionLegajo, id);
}

export const listarTipos = () => {
    tbl.innerHTML = '';
    fetch(LISTADO_TIPOS_URI, {method: GET_METHOD,
            headers: HEADER_APPLICATION_JSON,
    }).then(response => convertirEnJson(response))
    .then(datos => {
        if(datos && datos.length > 0)
            datos.forEach((x, i) => tbl.appendChild(getFilaTipos(x, i)));
        else {
            const fila = document.createElement("tr");
            const celda = document.createElement("td");
            celda.textContent = 'No hay datos';
            fila.appendChild(celda);
            tbl.appendChild(fila);
        }
    }).catch(error => {
        catchError(error);
    });
}

function eventoVerSecciones(e) {
    listarSecciones(this.closest("tr"));
}

export const listarSecciones = async (filaPadre) => {
    const filas = 7;
    var iconoMas = filaPadre.querySelector('span[name="ver-secciones"]');

    const id = filaPadre.getAttribute("data-id");
    const detalle = document.getElementById(`tipo-detalle-${id}`);
    if(detalle) {
        detalle.remove();
        iconoMas.classList.remove("fa-arrow-up");
        iconoMas.classList.add("fa-arrow-down");
    } else {
        const tablaDetalle = document.createElement("table");
        tablaDetalle.classList.add("table");
        tablaDetalle.classList.add("table-sm");

        const th1 = document.createElement("th");
        const th2 = document.createElement("th");
        const th3 = document.createElement("th");
        const th4 = document.createElement("th");
        th4.textContent = "#";
        const th5 = document.createElement("th");
        const th6 = document.createElement("th");
        th6.textContent = "Descripción";
        const th7 = document.createElement("th");
        th7.textContent = "Abreviatura";
        const th8 = document.createElement("th");
        th8.textContent = "Observaciones";

        const tr = document.createElement("tr");
        tr.appendChild(th1);
        tr.appendChild(th2);
        tr.appendChild(th3);
        tr.appendChild(th4);
        tr.appendChild(th5);
        tr.appendChild(th6);
        tr.appendChild(th7);
        tr.appendChild(th8);

        const thead = document.createElement("thead");
        thead.appendChild(tr);
        tablaDetalle.appendChild(thead);

        const tbody = document.createElement("tbody");
        tablaDetalle.appendChild(tbody);

        const titulo = document.createElement("h5");
        titulo.textContent = "Secciones";

        const btnNuevo = document.createElement("input");
        btnNuevo.setAttribute("data-id", id);
        btnNuevo.type = "button";
        btnNuevo.value = "Nuevo";
        btnNuevo.classList.add('btn');
        btnNuevo.classList.add('btn-success');
        btnNuevo.style.marginBottom = "10px";
        btnNuevo.addEventListener('click', eventoNuevaSeccion);

        const contenedor = document.createElement("div");
        contenedor.classList.add(`p-${filas}`);
        contenedor.style.padding = "15px 30px";
        contenedor.style.margin = "0 auto";
        contenedor.appendChild(titulo);
        contenedor.appendChild(btnNuevo);
        contenedor.appendChild(tablaDetalle);

        const tdContenedor = document.createElement("td");
        tdContenedor.colSpan = filas;
        tdContenedor.appendChild(contenedor);

        const trCabecera = document.createElement("tr");
        trCabecera.id = `tipo-detalle-${id}`;
        trCabecera.appendChild(tdContenedor);
        filaPadre.insertAdjacentElement("afterend", trCabecera);

        tbody.innerHTML = '';
        const url = LISTADO_SECCIONES_URI.replace("{id}", id);
        const rs = await fetch(url, {method: GET_METHOD,
            headers: HEADER_APPLICATION_JSON});
        if(rs.ok) {
            var datos = await rs.json();
            datos.forEach((x, i) =>
                tbody.appendChild(getFilaSecciones(x, i)));

            iconoMas.classList.remove("fa-arrow-down");
            iconoMas.classList.add("fa-arrow-up");
        } else
            alert('Ocurrió un error');
    }
}

async function eventoVerContenidos(e) {
    listarContenidos(this.closest("tr"));
}

export const listarContenidos = async(filaPadre) => {
    const filas = 8;
    var iconoMas = filaPadre.querySelector('span[name="ver-contenidos"]');

    const id = filaPadre.getAttribute("data-id");
    const detalle = document.getElementById(`seccion-detalle-${id}`);
    if(detalle) {
        detalle.remove();
        iconoMas.classList.remove("fa-arrow-up");
        iconoMas.classList.add("fa-arrow-down");
    } else {
        const tablaDetalle = document.createElement("table");
        tablaDetalle.classList.add("table");
        tablaDetalle.classList.add("table-sm");

        const url = LISTADO_CONTENIDOS_URI.replace("{id}", id);
        const rs = await fetch(url, {method: GET_METHOD, headers: HEADER_APPLICATION_JSON});
        if(rs.ok) {
            var datos = await rs.json();
            const th1 = document.createElement("th");
            const th2 = document.createElement("th");
            const th3 = document.createElement("th");
            const th4 = document.createElement("th");
            th4.textContent = "#";
            const th5 = document.createElement("th");
            const th6 = document.createElement("th");
            th6.textContent = "Descripción";
            const th7 = document.createElement("th");
            th7.textContent = "Abreviatura";
            const th8 = document.createElement("th");
            th8.textContent = "Observaciones";
            const th9 = document.createElement("th");
            th9.textContent = "¿Por Entidad?";
            const th10 = document.createElement("th");
            th10.textContent = "¿Obligatorio?";

            const tr = document.createElement("tr");
            tr.appendChild(th1);
            tr.appendChild(th2);
            tr.appendChild(th3);
            tr.appendChild(th4);
            tr.appendChild(th5);
            tr.appendChild(th6);
            tr.appendChild(th7);
            tr.appendChild(th8);
            tr.appendChild(th9);
            tr.appendChild(th10);

            const thead = document.createElement("thead");
            thead.appendChild(tr);
            tablaDetalle.appendChild(thead);

            const tbody = document.createElement("tbody");
            datos.forEach((x, i) =>
                tbody.appendChild(getFilaContenidos(x, i)));
            tablaDetalle.appendChild(tbody);

            const titulo = document.createElement("h5");
            titulo.textContent = "Contenidos";

            const btnNuevo = document.createElement("input");
            btnNuevo.type = "button";
            btnNuevo.value = "Nuevo";
            btnNuevo.classList.add('btn');
            btnNuevo.classList.add('btn-success');
            btnNuevo.style.marginBottom = "10px";
            btnNuevo.addEventListener('click', eventoNuevoContenido);

            const contenedor = document.createElement("div");
            contenedor.classList.add(`p-${filas}`);
            contenedor.style.padding = "15px 30px 30px 30px";
            contenedor.style.margin = "0 auto";
            contenedor.appendChild(titulo);
            contenedor.appendChild(btnNuevo);
            contenedor.appendChild(tablaDetalle);

            const tdContenedor = document.createElement("td");
            tdContenedor.colSpan = filas;
            tdContenedor.appendChild(contenedor);

            const trCabecera = document.createElement("tr");
            trCabecera.id = `seccion-detalle-${id}`;
            trCabecera.appendChild(tdContenedor);
            filaPadre.insertAdjacentElement("afterend", trCabecera);

            iconoMas.classList.remove("fa-arrow-down");
            iconoMas.classList.add("fa-arrow-up");
        } else
            alert('Ocurrió un error');
    }
}

function getFilaTipos(x, i) {
    const fila = document.createElement("tr");
    const contador = i + 1;

    const estado = document.createElement("td");
    const iconoEstado = document.createElement("span");
    iconoEstado.classList.add("fa");
    iconoEstado.classList.add("fa-circle");
    iconoEstado.style.color = x.estado === 'Vigente' ? 'green' : 'red';
    iconoEstado.style.paddingRight = '5px';
    estado.appendChild(iconoEstado);

    const editar = document.createElement("td");
    const iconoEditar = document.createElement("span");
    iconoEditar.classList.add("fa");
    iconoEditar.classList.add("fa-edit");
    iconoEditar.style.color = 'blue';
    iconoEditar.style.cursor = 'pointer';
    iconoEditar.style.paddingRight = '5px';

    const eliminar = document.createElement("td");
    const iconoEliminar = document.createElement("span");
    iconoEliminar.classList.add("fa");
    iconoEliminar.classList.add("fa-times");
    iconoEliminar.style.cursor = 'pointer';
    iconoEliminar.style.color = 'red';

    const enlaceEditar = document.createElement("a");
    enlaceEditar.appendChild(iconoEditar);
    enlaceEditar.appendChild(iconoEditar);
    editar.appendChild(enlaceEditar);
    enlaceEditar.addEventListener('click', eventoEditarTipo);

    const enlaceEliminar = document.createElement("a");
    enlaceEliminar.appendChild(iconoEliminar);
    eliminar.appendChild(enlaceEliminar);
    enlaceEliminar.addEventListener('click', eliminarTipo);

    const correlativo = document.createElement("td");
    correlativo.textContent = contador;

    const mas = document.createElement("td");
    const iconoMas = document.createElement("span");
    iconoMas.setAttribute("name", "ver-secciones");
    iconoMas.style.cursor = 'pointer';
    iconoMas.style.color = 'blue';
    iconoMas.classList.add("fa");
    iconoMas.classList.add("fa-arrow-down");
    mas.appendChild(iconoMas);
    iconoMas.addEventListener('click', eventoVerSecciones);

    const descripcion = document.createElement("td");
    descripcion.textContent = x.descripcion;

    const abreviatura = document.createElement("td");
    abreviatura.textContent = x.abreviatura;

    fila.setAttribute("data-id", x.id);
    fila.appendChild(estado);
    fila.appendChild(editar);
    fila.appendChild(eliminar);
    fila.appendChild(correlativo);
    fila.appendChild(mas);
    fila.appendChild(descripcion);
    fila.appendChild(abreviatura);

    return fila;
}

function getFilaSecciones(x, i) {
    const fila = document.createElement("tr");

    const estado = document.createElement("td");
    const iconoEstado = document.createElement("span");
    iconoEstado.classList.add("fa");
    iconoEstado.classList.add("fa-circle");
    iconoEstado.style.color = x.estado === 'Vigente' ? 'green' : 'red';
    iconoEstado.style.paddingRight = '5px';
    estado.appendChild(iconoEstado);

    const iconoEditar = document.createElement("span");
    iconoEditar.classList.add("fa");
    iconoEditar.classList.add("fa-edit");
    iconoEditar.style.color = 'blue';
    iconoEditar.style.cursor = 'pointer';
    iconoEditar.style.paddingRight = '5px';

    const enlaceEditar = document.createElement("a");
    enlaceEditar.appendChild(iconoEditar);

    const editar = document.createElement("td");
    editar.appendChild(enlaceEditar);

    enlaceEditar.addEventListener('click', eventoEditarSeccion);

    const eliminar = document.createElement("td");
    const iconoEliminar = document.createElement("span");
    iconoEliminar.classList.add("fa");
    iconoEliminar.classList.add("fa-times");
    iconoEliminar.style.cursor = 'pointer';
    iconoEliminar.style.color = 'red';

    const enlaceEliminar = document.createElement("a");
    enlaceEliminar.appendChild(iconoEliminar);
    eliminar.appendChild(enlaceEliminar);
    enlaceEliminar.addEventListener('click', eliminarSecciones);

    const correlativo = document.createElement("td");
    correlativo.textContent = x.numeracion;

    const mas = document.createElement("td");
    const iconoMas = document.createElement("span");
    iconoMas.setAttribute("name", "ver-contenidos");
    iconoMas.style.cursor = 'pointer';
    iconoMas.style.color = 'blue';
    iconoMas.classList.add("fa");
    iconoMas.classList.add("fa-arrow-down");
    mas.appendChild(iconoMas);
    iconoMas.addEventListener('click', eventoVerContenidos);

    const descripcion = document.createElement("td");
    descripcion.textContent = x.descripcion;
    descripcion.classList.add("nowrap");
    descripcion.style.textAlign = "left";
    descripcion.style.paddingLeft = "10px";
    descripcion.style.paddingRight = "10px";
    descripcion.style.minWidth = "450px";
    descripcion.style.maxWidth = "450px";

    const abreviatura = document.createElement("td");
    abreviatura.textContent = x.abreviatura;
    abreviatura.classList.add("nowrap");
    abreviatura.style.textAlign = "left";
    abreviatura.style.paddingLeft = "10px";
    abreviatura.style.paddingRight = "10px";
    abreviatura.style.minWidth = "250px";

    const observaciones = document.createElement("td");
    observaciones.textContent = x.observaciones;
    observaciones.classList.add("nowrap");
    observaciones.style.textAlign = "left";
    observaciones.style.paddingLeft = "10px";
    observaciones.style.paddingRight = "10px";
    observaciones.style.minWidth = "450px";
    observaciones.style.maxWidth = "450px";

    fila.setAttribute("data-id", x.id);
    fila.appendChild(estado);
    fila.appendChild(editar);
    fila.appendChild(eliminar);
    fila.appendChild(correlativo);
    fila.appendChild(mas);
    fila.appendChild(descripcion);
    fila.appendChild(abreviatura);
    fila.appendChild(observaciones);

    return fila;
}

function getFilaContenidos(x, i) {
    const fila = document.createElement("tr");

    const estado = document.createElement("td");
    const iconoEstado = document.createElement("span");
    iconoEstado.classList.add("fa");
    iconoEstado.classList.add("fa-circle");
    iconoEstado.style.color = x.estado === 'Vigente' ? 'green' : 'red';
    iconoEstado.style.paddingRight = '5px';
    estado.appendChild(iconoEstado);

    const editar = document.createElement("td");
    const iconoEditar = document.createElement("span");
    iconoEditar.classList.add("fa");
    iconoEditar.classList.add("fa-edit");
    iconoEditar.style.color = 'blue';
    iconoEditar.style.cursor = 'pointer';
    iconoEditar.style.paddingRight = '5px';

    const eliminar = document.createElement("td");
    const iconoEliminar = document.createElement("span");
    iconoEliminar.classList.add("fa");
    iconoEliminar.classList.add("fa-times");
    iconoEliminar.style.cursor = 'pointer';
    iconoEliminar.style.color = 'red';

    const enlaceEditar = document.createElement("a");
    enlaceEditar.appendChild(iconoEditar);
    editar.appendChild(enlaceEditar);
    enlaceEditar.addEventListener('click', eventoEditarContenido);

    const enlaceEliminar = document.createElement("a");
    enlaceEliminar.appendChild(iconoEliminar);
    eliminar.appendChild(enlaceEliminar);
    enlaceEliminar.addEventListener('click', eliminarContenidos);

    const correlativo = document.createElement("td");
    correlativo.textContent = x.numeracion;

    const mas = document.createElement("td");

    const descripcion = document.createElement("td");
    descripcion.textContent = x.descripcion;
    descripcion.classList.add("nowrap");
    descripcion.style.textAlign = "left";
    descripcion.style.paddingLeft = "10px";
    descripcion.style.paddingRight = "10px";
    descripcion.style.minWidth = "430px";
    descripcion.style.maxWidth = "430px";

    const abreviatura = document.createElement("td");
    abreviatura.textContent = x.abreviatura;
    abreviatura.classList.add("nowrap");
    abreviatura.style.textAlign = "left";
    abreviatura.style.paddingLeft = "10px";
    abreviatura.style.paddingRight = "10px";
    abreviatura.style.minWidth = "250px";

    const observaciones = document.createElement("td");
    observaciones.textContent = x.observaciones;
    observaciones.classList.add("nowrap");
    observaciones.style.textAlign = "left";
    observaciones.style.paddingLeft = "10px";
    observaciones.style.paddingRight = "10px";
    observaciones.style.minWidth = "230px";

    const entidad = document.createElement("td");
    entidad.textContent = x.porEntidad ? 'Si' : 'No';
    entidad.classList.add("nowrap");
    entidad.style.textAlign = "center";
    entidad.style.paddingLeft = "10px";
    entidad.style.paddingRight = "10px";
    entidad.style.minWidth = "120px";
    entidad.style.maxWidth = "120px";

    const obligatorio = document.createElement("td");
    obligatorio.textContent = x.obligatorio ? 'Si' : 'No';
    obligatorio.classList.add("nowrap");
    obligatorio.style.textAlign = "center";
    obligatorio.style.paddingLeft = "10px";
    obligatorio.style.paddingRight = "10px";
    obligatorio.style.minWidth = "70px";
    obligatorio.style.maxWidth = "70px";

    fila.setAttribute("data-id", x.id);
    fila.appendChild(estado);
    fila.appendChild(editar);
    fila.appendChild(eliminar);
    fila.appendChild(correlativo);
    fila.appendChild(mas);
    fila.appendChild(descripcion);
    fila.appendChild(abreviatura);
    fila.appendChild(observaciones);
    fila.appendChild(entidad);
    fila.appendChild(obligatorio);

    return fila;
}

async function eliminarTipo() {
    const rpta = confirm('¿Desea eliminar?');
    if(!rpta)
        return;

    const tr = this.closest("tr");
    const id = tr.getAttribute("data-id");
    const opciones = {method: DELETE_METHOD, headers: HEADER_APPLICATION_JSON};
    const rs = await fetch(ELIMINACION_TIPOS_URI.replace("{id}", id), opciones)
    if(rs.status === 204) {
        listarTipos();
        alert('Eliminado satisfactoriamente');
    } else
        alert('Ocurrió un error');
}

async function eliminarSecciones() {
    const rpta = confirm('¿Desea eliminar?');
    if(!rpta)
        return;

    const tr = this.closest("tr");
    const id = tr.getAttribute("data-id");
    const opciones = {method: DELETE_METHOD, headers: HEADER_APPLICATION_JSON};

    const rs = await fetch(ELIMINACION_SECCIONES_URI.replace("{id}", id), opciones)
    if(rs.status === 204) {
        const div = tr.closest("div");
        const filaHija = div.closest("tr");
        const filaPadre = filaHija.previousElementSibling;
        listarSecciones(filaPadre);
        listarSecciones(filaPadre);
        alert('Eliminado satisfactoriamente');
    } else
        alert('Ocurrió un error');
}

async function eliminarContenidos() {
    const rpta = confirm('¿Desea eliminar?');
    if(!rpta)
        return;

    const tr = this.closest("tr");
    const id = tr.getAttribute("data-id");
    const opciones = {method: DELETE_METHOD, headers: HEADER_APPLICATION_JSON};

    const rs = await fetch(ELIMINACION_CONTENIDOS_URI.replace("{id}", id), opciones)
    if(rs.status === 204) {
        const div = tr.closest("div");
        const filaHija = div.closest("tr");
        const filaPadre = filaHija.previousElementSibling;
        listarContenidos(filaPadre);
        listarContenidos(filaPadre);
        alert('Eliminado satisfactoriamente');
    } else
        alert('Ocurrió un error');
}