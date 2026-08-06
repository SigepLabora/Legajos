export const convertirEnJson = (response) => {
    if(response.ok)
        return response.json();
    console.log(response);
    throw new Error(response.message);
}

export const catchError = (error) => {
    console.log("error en la respuesta => ", error);
    alert('¡Ocurrió un error!');
}

export const HEADER_APPLICATION_JSON = {'Content-Type': 'application/json'};
export const GET_METHOD = 'GET';
export const POST_METHOD = 'POST';
export const PUT_METHOD = 'PUT';
export const PATCH_METHOD = 'PATCH';
export const DELETE_METHOD = 'DELETE';