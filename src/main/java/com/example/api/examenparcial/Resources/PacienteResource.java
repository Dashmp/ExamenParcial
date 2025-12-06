package com.example.api.examenparcial.Resources;
/* Autor: Dilan Salazar
Fecha: 2025-06-12
Descripción: Controlador REST que expone los endpoints para la gestión de pacientes.
*/
import com.example.api.examenparcial.DAO.PacienteDAO;
import com.example.api.examenparcial.Models.Paciente;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/pacientes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PacienteResource {

    private PacienteDAO pacienteDAO = new PacienteDAO();

    /**
     * Endpoint GET para obtener la lista completa de pacientes.
     * @return Lista de objetos Paciente en formato JSON.
     */
    @GET
    public List<Paciente> getPacientes() {
        return pacienteDAO.findAll();
    }

    /**
     * Endpoint GET para buscar un paciente específico por su ID.
     * @param id Identificador único del paciente.
     * @return Response 200 con el paciente si existe, o 404 si no se encuentra.
     */
    @GET
    @Path("/{id}")
    public Response getPaciente(@PathParam("id") int id) {
        Paciente p = pacienteDAO.find(id);
        if (p != null) {
            return Response.ok(p).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }

    /**
     * Endpoint POST para registrar un nuevo paciente.
     * @param paciente Objeto JSON recibido en el cuerpo de la petición.
     * @return Response 201 (Created) si se guarda, o 500 si hay error.
     */
    @POST
    public Response createPaciente(Paciente paciente) {
        // Guardamos el resultado (true o false)
        boolean exito = pacienteDAO.save(paciente);

        if (exito) {
            // Si guardó, retornamos 201 CREATED
            return Response.status(Response.Status.CREATED).entity(paciente).build();
        } else {
            // Si falló (ej. base de datos apagada), retornamos 500 SERVER ERROR
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"No se pudo guardar el paciente. Verifique la base de datos.\"}")
                    .build();
        }
    }

    /**
     * Endpoint PUT para actualizar los datos de un paciente existente.
     * @param id ID del paciente a actualizar.
     * @param paciente Objeto con los nuevos datos.
     * @return Response 200 (OK) si se actualiza, o 500 si falla.
     */
    @PUT
    @Path("/{id}")
    public Response updatePaciente(@PathParam("id") int id, Paciente paciente) {
        boolean exito = pacienteDAO.update(id, paciente);
        if (exito) {
            return Response.ok().build();
        } else {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Endpoint DELETE para eliminar un paciente por su ID.
     * @param id ID del paciente a eliminar.
     * @return Response 204 (No Content) si se elimina, o 404 si no existe.
     */
    @DELETE
    @Path("/{id}")
    public Response deletePaciente(@PathParam("id") int id) {
        boolean exito = pacienteDAO.delete(id);

        if (exito) {
            // 204 NO CONTENT es el estándar para borrados exitosos
            return Response.noContent().build();
        } else {
            // 404 NOT FOUND si el ID no existía
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}