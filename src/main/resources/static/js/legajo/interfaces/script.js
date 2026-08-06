import { convertirEnJson, catchError, HEADER_APPLICATION_JSON,
 GET_METHOD, POST_METHOD, DELETE_METHOD } from '/js/utilitarios/api.js';
import { nuevaInterfaz, editarInterfaz } from './modal/script.js';

const URI_BASE = '/api/interfaces_legajo';
const LISTADO_URI = URI_BASE;
const ELIMINACION_URI = URI_BASE;
const MIGRACION_URI = URI_BASE + '/migrar';
const modalGuardado = document.getElementById('modal-guardado');

let MAPA_ID;
let tblInterfaz;

window.addEventListener("load", inicializar);

function inicializar() {
    const btnNuevo = document.getElementById('btnNuevo');
    const elemento = document.getElementById('tblInterfaz');

    tblInterfaz = elemento.querySelector("tbody");
    if (!tblInterfaz) {
        tblInterfaz = document.createElement("tbody");
        elemento.appendChild(tblInterfaz);
    }

    listar();

    btnNuevo.addEventListener('click', eventoBtnNuevo);
}

function eventoBtnNuevo(e) {
    e.preventDefault();
    nuevaInterfaz(modalGuardado);
}

function eventoBtnEditar(x) {
    const data = getData(this, x);
    if(!data)
        return;
    editarInterfaz(modalGuardado, data);
}

function eventoBtnEliminar(x) {
    const data = getData(this, x);
    const rpta = confirm('¿Desea eliminar esta interfaz?');
    if(!data || !rpta)
        return;
    eliminar(data.id);
}

export const listar = () => {
    tblInterfaz.innerHTML = '';
    fetch(LISTADO_URI, {method: GET_METHOD,
            headers: HEADER_APPLICATION_JSON,
    }).then(response => convertirEnJson(response))
    .then(datos => {
        if(datos && datos.length > 0) {
            MAPA_ID = new Map();
            datos.forEach((x, i) => tblInterfaz.appendChild(getFila(x, i)));
        } else {
            const fila = document.createElement("tr");
            const celda = document.createElement("td");
            celda.textContent = 'No hay datos';
            fila.appendChild(celda);
            tblInterfaz.appendChild(fila);
        }
    }).catch(error => {
        catchError(error);
    });
}

async function eliminar(id) {
    try {
        const response = await fetch(ELIMINACION_URI + `/${id}`,
            {method: DELETE_METHOD, headers: HEADER_APPLICATION_JSON})
        if(response.status == 204)
            listar();
        else
            throw new Error(response);
    } catch(error) {
        catchError(error);
    }
}

async function migrar(id) {
    try {
        const response = await fetch(MIGRACION_URI + `/${id}`,
            {method: POST_METHOD, headers: HEADER_APPLICATION_JSON})
        if(response.status == 200) {
            listar();
            alert('¡Migración iniciada!');
        } else
            throw new Error(response);
    } catch(error) {
        catchError(error);
    }
}

function getData(enlace, x) {
    const fila = enlace.closest("tr");
    const input = fila.querySelector("td:nth-child(1) input[type='hidden']");
    const id = parseInt(input.value);
    if(MAPA_ID.has(id)) {
        return MAPA_ID.get(id);
    } else {
        alert('¡Id incorrecto!');
        return;
    }
}

function getFila(x, i) {
    const fila = document.createElement("tr");
    const contador = i + 1;

    const correlativo = document.createElement("td");
    correlativo.textContent = contador;

    const id = document.createElement("input");
    id.type = "hidden";
    id.name = "id";
    id.value = contador;

    MAPA_ID.set(contador, x);

    correlativo.appendChild(id);

    const iconoEditar = document.createElement("span");
    iconoEditar.classList.add("fa");
    iconoEditar.classList.add("fa-edit");
    iconoEditar.style.color = 'blue';
    iconoEditar.style.cursor = 'pointer';
    iconoEditar.style.paddingRight = '5px';

    const iconoEliminar = document.createElement("span");
    iconoEliminar.classList.add("fa");
    iconoEliminar.classList.add("fa-times");
    iconoEliminar.style.cursor = 'pointer';
    iconoEliminar.style.color = 'red';

    const enlaceEditar = document.createElement("a");
    enlaceEditar.appendChild(iconoEditar);
    enlaceEditar.addEventListener('click', eventoBtnEditar);

    const enlaceEliminar = document.createElement("a");
    enlaceEliminar.appendChild(iconoEliminar);
    enlaceEliminar.addEventListener('click', eventoBtnEliminar);

    const opciones = document.createElement("td");
    opciones.appendChild(enlaceEditar);
    opciones.appendChild(enlaceEliminar);

    const tipo = document.createElement("td");
    tipo.textContent = x.tipo.abreviatura;

    const seccion = document.createElement("td");
    seccion.textContent = x.seccion.abreviatura;

    const contenido = document.createElement("td");
    contenido.textContent = x.contenido.abreviatura;

    const interfaz = document.createElement("td");
    interfaz.textContent = x.interfaz;

    const estado = x.estadoMigracion;
    let btnMigrar;

    if(estado && (estado == 'Culminado' || estado == 'No Ejecutado')) {
        btnMigrar = document.createElement("input");
        btnMigrar.type = 'button';
        btnMigrar.value = "Migrar";
        btnMigrar.classList.add('btn');
        btnMigrar.classList.add('btn-secondary');
        btnMigrar.classList.add('btn-sm');
    } else {
        btnMigrar = document.createElement("label");
        btnMigrar.textContent = '-';
    }

    btnMigrar.addEventListener('click', (e) => migrar(x.id));

    const accion = document.createElement("td");
    accion.appendChild(btnMigrar);

    const estadoMigracion = document.createElement("td");
    estadoMigracion.textContent = x.estadoMigracion;
    
    const inicioMigracion = document.createElement("td");
    inicioMigracion.appendChild(formatearFechaEn2Filas(x.fechaInicioMigracion));
    
    const finMigracion = document.createElement("td");
    finMigracion.appendChild(formatearFechaEn2Filas(x.fechaFinMigracion));

    fila.appendChild(correlativo);
    fila.appendChild(opciones);
    fila.appendChild(tipo);
    fila.appendChild(seccion);
    fila.appendChild(contenido);
    fila.appendChild(interfaz);
    fila.appendChild(accion);
    fila.appendChild(estadoMigracion);
    fila.appendChild(inicioMigracion);
    fila.appendChild(finMigracion);

    return fila;
}

function formatearFechaEn2Filas(fecha) {
    const div = document.createElement('div');
    if(tieneEspacio(fecha)) {
        let palabras = fecha.split(" ");
        const lbl0 = document.createElement('label');
        lbl0.textContent = palabras[0];
        
        const lbl1 = document.createElement('label');
        lbl1.textContent = palabras[1];
        
        div.appendChild(lbl0);
        div.appendChild(document.createElement('br'));
        div.appendChild(lbl1);
    } else
        div.textContent = fecha;
    return div;
}

function tieneEspacio(x) {
    return x && x != null && x.includes(" ");
}