package com.example.api.examenparcial.Filter;
/* Autor: Dilan Salazar
Fecha: 2025-06-12
Descripción: Filtro para habilitar CORS (Cross-Origin Resource Sharing) y permitir peticiones desde el Frontend.
*/
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
public class CorsFilter implements ContainerResponseFilter {

    /**
     * Intercepta la respuesta del servidor para agregar las cabeceras necesarias de CORS.
     */
    @Override
    public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext) throws IOException {
    //Habilita CORS para ser usada desde el frontend
        responseContext.getHeaders().add("Access-Control-Allow-Origin", "http://localhost:5173");
        responseContext.getHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, OPTIONS");
        responseContext.getHeaders().add("Access-Control-Allow-Headers", "Content-Type");
    }
}