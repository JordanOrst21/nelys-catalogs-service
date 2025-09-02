package com.nelys.pizza.resource;

import com.nelys.pizza.bussines.domain.dto.response.GenericResponse;
import com.nelys.pizza.bussines.dto.AreaDTO;
import com.nelys.pizza.bussines.service.impl.AreaServiceImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
@Path("/area")
@Tag(name = "Area resource", description = "Servicio para areas")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AreaResource {

    @Inject
    AreaServiceImpl areaServiceImpl;

    @POST
    @Path("/create")
    @Operation(summary = "Crear un area", description = "Crea un area nueva")
    public Response saveArea(@Valid AreaDTO dto){
        AreaDTO savedDTO = areaServiceImpl.save(dto);
        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.CREATED.toString());
        response.setMessage("Area guardada");
        Map<String, Object> info = new HashMap<>();
        info.put("area", savedDTO);
        response.setInformation(info);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/update")
    @Operation(summary = "Actualizar un area", description = "Actualiza los datos de un area existente")
    public Response updateArea(@Valid AreaDTO dto) {
        GenericResponse response = new GenericResponse();
        Map<String, Object> info = new HashMap<>();
        try {
            AreaDTO updatedDTO = areaServiceImpl.update(dto);
            response.setCodeStatus(Response.Status.OK.toString());
            response.setMessage("Area actualizada correctamente");
            info.put("success", true);
            info.put("area", updatedDTO);
            response.setInformation(info);
            return Response.ok(response).build();
        } catch (Exception e) {
            response.setCodeStatus(Response.Status.NOT_FOUND.toString());
            response.setMessage("No se pudo actualizar el area: " + e.getMessage());
            info.put("success", false);
            response.setInformation(info);
            return Response.status(Response.Status.NOT_FOUND).entity(response).build();
        }
    }

    @DELETE
    @Path("/delete/{id}")
    @Operation(summary = "Eliminar area", description = "Elimina un area por su ID")
    public Response deleteArea(@PathParam("id") Integer id) {
        GenericResponse response = new GenericResponse();
        Map<String, Object> info = new HashMap<>();
        try {
            areaServiceImpl.delete(id);
            response.setCodeStatus(Response.Status.OK.toString());
            response.setMessage("Area eliminada correctamente");
            info.put("success", true);
            response.setInformation(info);
            return Response.ok(response).build();
        } catch (Exception e) {
            response.setCodeStatus(Response.Status.NOT_FOUND.toString());
            response.setMessage("No se pudo eliminar el area: " + e.getMessage());
            info.put("success", false);
            response.setInformation(info);
            return Response.status(Response.Status.NOT_FOUND).entity(response).build();
        }
    }

    @GET
    @Path("/list")
    @Operation(summary = "Obtener todas las areas", description = "Devuelve la lista de todas las areas")
    public Response listAreas() {
        List<AreaDTO> areas = areaServiceImpl.findAll();
        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.OK.toString());
        response.setMessage("Lista de areas");
        Map<String, Object> info = new HashMap<>();
        info.put("areas", areas);
        response.setInformation(info);
        return Response.ok(response).build();
    }
}
