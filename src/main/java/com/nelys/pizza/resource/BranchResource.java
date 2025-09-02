package com.nelys.pizza.resource;

import com.nelys.pizza.bussines.domain.dto.response.GenericResponse;
import com.nelys.pizza.bussines.dto.BranchDTO;
import com.nelys.pizza.bussines.service.impl.BranchServiceImpl;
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
@Path("/branch")
@Tag(name = "Branch resource", description = "Servicio para sucursales")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class BranchResource {

    @Inject
    BranchServiceImpl branchService;

    @POST
    @Path("/create")
    @Operation(summary = "Crear sucursal", description = "Crea una nueva sucursal")
    public Response saveBranch(@Valid BranchDTO dto) {
        BranchDTO savedDTO = branchService.save(dto);
        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.CREATED.toString());
        response.setMessage("Sucursal guardada");
        Map<String, Object> info = new HashMap<>();
        info.put("branch", savedDTO);
        response.setInformation(info);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @PUT
    @Path("/update")
    @Operation(summary = "Actualizar sucursal", description = "Actualiza los datos de una sucursal existente")
    public Response updateBranch(@Valid BranchDTO dto) {
        GenericResponse response = new GenericResponse();
        Map<String, Object> info = new HashMap<>();
        try {
            BranchDTO updatedDTO = branchService.update(dto);
            response.setCodeStatus(Response.Status.OK.toString());
            response.setMessage("Sucursal actualizada correctamente");
            info.put("success", true);
            info.put("branch", updatedDTO);
            response.setInformation(info);
            return Response.ok(response).build();
        } catch (Exception e) {
            response.setCodeStatus(Response.Status.NOT_FOUND.toString());
            response.setMessage("No se pudo actualizar la sucursal: " + e.getMessage());
            info.put("success", false);
            response.setInformation(info);
            return Response.status(Response.Status.NOT_FOUND).entity(response).build();
        }
    }

    @DELETE
    @Path("/delete/{id}")
    @Operation(summary = "Eliminar sucursal", description = "Elimina una sucursal por su ID")
    public Response deleteBranch(@PathParam("id") Integer id) {
        GenericResponse response = new GenericResponse();
        Map<String, Object> info = new HashMap<>();
        try {
            branchService.delete(id);
            response.setCodeStatus(Response.Status.OK.toString());
            response.setMessage("Sucursal eliminada correctamente");
            info.put("success", true);
            response.setInformation(info);
            return Response.ok(response).build();
        } catch (Exception e) {
            response.setCodeStatus(Response.Status.NOT_FOUND.toString());
            response.setMessage("No se pudo eliminar la sucursal: " + e.getMessage());
            info.put("success", false);
            response.setInformation(info);
            return Response.status(Response.Status.NOT_FOUND).entity(response).build();
        }
    }

    @GET
    @Path("/list")
    @Operation(summary = "Obtener todas las sucursales", description = "Devuelve la lista de todas las sucursales")
    public Response listBranches() {
        List<BranchDTO> branches = branchService.findAll();
        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.OK.toString());
        response.setMessage("Lista de sucursales");
        Map<String, Object> info = new HashMap<>();
        info.put("branches", branches);
        response.setInformation(info);
        return Response.ok(response).build();
    }
}
