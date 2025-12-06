package com.example.api.examenparcial;
/* Autor: Dilan Salazar
Fecha: 2025-06-12
Descripción: Configuración principal de la aplicación JAX-RS.
*/
import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/**
 * Define la ruta base para todos los servicios REST de la aplicación.
 */
@ApplicationPath("/api")
public class RestApplication extends Application {
}