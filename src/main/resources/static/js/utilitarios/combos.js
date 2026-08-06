import { convertirEnJson } from '../utilitarios/api.js';

const URI_COMBOS = '/api/combo';
const MESES_URI = `${URI_COMBOS}/meses`;
const TIPO_SEDE_URI = `${URI_COMBOS}/tipo-sede`;
const DEPENDENCIA_URI = `${URI_COMBOS}/dependencia`;
const DEPENDENCIA_POR_TIPO_SEDE_URI = `${URI_COMBOS}/dependencia/por-tipo-sede/`;
const REGIMEN_LABORAL_URI = `${URI_COMBOS}/regimen-laboral`;
const CONDICION_LABORAL_URI = `${URI_COMBOS}/condicion-laboral`;
const CONDICION_LABORAL_POR_REGIMEN_LABORAL_URI = `${URI_COMBOS}/condicion-laboral/por-regimen-laboral/`;
const HEADER_APPLICATION_JSON = {'Content-Type': 'application/json'};
const TODOS = 'Todos';
const TODAS = 'Todas';
const ARGUMENTOS_COMBO = {method: 'GET', headers: HEADER_APPLICATION_JSON}

export const apiMeses = () => fetch(MESES_URI, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODOS));

export const apiTipoSede = () => fetch(TIPO_SEDE_URI, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODAS));

export const apiDependencia = () => fetch(DEPENDENCIA_URI, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODAS));

export const apiDependenciaPorTipoSede = (idTipoSede) => fetch(DEPENDENCIA_POR_TIPO_SEDE_URI + idTipoSede, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODAS));

export const apiRegimenLaboral = () => fetch(REGIMEN_LABORAL_URI, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODOS));

export const apiCondicionLaboral = () => fetch(CONDICION_LABORAL_URI, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODOS));

export const apiCondicionLaboralPorRegimenLaboral = (idRegimenLaboral) => fetch(CONDICION_LABORAL_POR_REGIMEN_LABORAL_URI + idRegimenLaboral, ARGUMENTOS_COMBO)
    .then(response => convertirEnJson(response))
    .then(response => agregarOpcionTodos(response, TODOS));

function agregarOpcionTodos(listaJson, nombreParaElementoDeTodos) {
    if(nombreParaElementoDeTodos)
        listaJson.unshift({"id": -1, "descripcion": nombreParaElementoDeTodos, "abreviatura": nombreParaElementoDeTodos});
    return listaJson;
}