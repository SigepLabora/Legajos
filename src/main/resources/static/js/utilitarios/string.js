export const tieneDatos = (str) => {
     return typeof str === "string" && str.trim() !== "";
}

export const noTieneDatos = (str) => {
     return !tieneDatos(str);
}