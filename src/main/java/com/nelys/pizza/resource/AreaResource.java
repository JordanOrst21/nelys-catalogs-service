package com.nelys.pizza.resource;

import com.nelys.pizza.bussines.domain.dto.response.GenericResponse;
import com.nelys.pizza.bussines.dto.AreaDTO;
import com.nelys.pizza.bussines.service.impl.AreaServiceImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.HashMap;
import java.util.Map;

@ApplicationScoped
@Path("/area")
@Tag(name = "Area resource", description = "Servicio para area")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AreaResource {

    @Inject
    AreaServiceImpl areaServiceImpl;

    @POST
    @Operation(summary = "Crear un area", description = "Crea una area")
    public Response saveArea(@Valid AreaDTO dto){
        AreaDTO saveDTO = areaServiceImpl.save(dto);
        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.CREATED.toString());
        response.setMessage("Escala guardada");
        Map<String, Object> info = new HashMap<>();
        info.put("area", saveDTO);
        response.setInformation(info);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }
}