import { FILAS_POR_PAGINA } from '../utilitarios/constantes.js';

export const cargarPaginado = (navPaginado, paginaActual, contador, actualizarPaginado, filtros) => {
    let paginado = `
    <ul class="pagination">
        <li class="page-item">
            <label class="medio" style="margin-right: 5px;">#</label>
            <label class="medio" style="margin-right: 10px;">${contador}</label>
        </li>
    `;

    const paginaMaxima = parseInt(getPaginaMaxima(contador));
    const hayPaginaAnterior = paginaActual > 0;
    const hayMasDeUnaPagina = contador > FILAS_POR_PAGINA;
    const hayPaginaSiguiente = hayMasDeUnaPagina && paginaActual < paginaMaxima;

    paginado += `
    <li id="lbl-pagina-inicial" class="page-item">
        <a id="link-pagina-inicial" class="page-link" href="javascript:void(0)" aria-label="Primero">
            <span aria-hidden="true">&laquo;&laquo;</span>
        </a>
    </li>

    <li id="lbl-pagina-anterior" class="page-item">
        <a id="link-pagina-anterior" class="page-link" href="javascript:void(0)" aria-label="Anterior">
            <span aria-hidden="true">&laquo;</span>
        </a>
    </li>`;

    paginado += `
    <li class="page-item">
        <a id="link-pagina-actual" class="page-link" href="javascript:void(0)">${paginaActual + 1}</a>
    </li>`;


    paginado += `
    <li id="lbl-pagina-siguiente" class="page-item">
        <a id="link-pagina-siguiente" class="page-link" href="javascript:void(0)" aria-label="Siguiente">
            <span aria-hidden="true">&raquo;</span>
        </a>
    </li>
    <li id="lbl-pagina-final" class="page-item">
        <a id="link-pagina-final" class="page-link" href="javascript:void(0)" aria-label="Último">
            <span aria-hidden="true">&raquo;&raquo;</span>
        </a>
    </li>`;

    paginado += "</ul>";
    navPaginado.innerHTML = paginado;

    if(hayPaginaAnterior) {
        document.getElementById('link-pagina-inicial').addEventListener('click', () => modificarPagina(0, contador, filtros, actualizarPaginado));
        document.getElementById('link-pagina-anterior').addEventListener('click', () => modificarPagina(paginaActual - 1, contador, filtros, actualizarPaginado));
    }

    if(hayPaginaSiguiente) {
        document.getElementById('link-pagina-siguiente').addEventListener('click', () => modificarPagina(paginaActual + 1, contador, filtros, actualizarPaginado));
        document.getElementById('link-pagina-final').addEventListener('click', () => modificarPagina(paginaMaxima, contador, filtros, actualizarPaginado));
    }
};

function getPaginaMaxima(contador) {
    const paginas = contador / FILAS_POR_PAGINA;
    if(contador % FILAS_POR_PAGINA > 0)
        return paginas;
    return paginas - 1;
}

function modificarPagina(nuevaPaginaActual, contador, filtros, actualizarPaginado) {
    const json = JSON.parse(filtros);
    json.paginaActual = nuevaPaginaActual;
    filtros = JSON.stringify(json);
    actualizarPaginado(nuevaPaginaActual, contador, filtros)
}