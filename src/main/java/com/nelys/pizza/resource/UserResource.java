package com.nelys.pizza.resource;

import com.nelys.pizza.bussines.domain.dto.response.GenericResponse;
import com.nelys.pizza.bussines.dto.UserDTO;
import com.nelys.pizza.bussines.service.impl.UserServiceImpl;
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
@Path("/user")
@Tag(name = "User resource", description = "Servicio para usuarios")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserServiceImpl userServiceImpl;

    @POST
    @Path("/create")
    @Operation(summary = "Crear un usuario", description = "Crea un usuario nuevo con contraseña cifrada")
    public Response saveUser(@Valid UserDTO dto){
        UserDTO savedDTO = userServiceImpl.save(dto);
        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.CREATED.toString());
        response.setMessage("Usuario guardado");
        Map<String, Object> info = new HashMap<>();
        info.put("user", savedDTO);
        response.setInformation(info);
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    @POST
    @Path("/login")
    @Operation(summary = "Login de usuario", description = "Valida usuario y contraseña")
    public Response login(@Valid UserDTO dto){
        boolean valid = userServiceImpl.validateUser(dto.getName(), dto.getPassword());
        GenericResponse response = new GenericResponse();
        Map<String, Object> info = new HashMap<>();

        if(valid){
            response.setCodeStatus(Response.Status.OK.toString());
            response.setMessage("Login exitoso");
            boolean valido = userServiceImpl.validateUser(dto.getName(), dto.getPassword());

            if(valido){
                UserDTO userDto = userServiceImpl.findByName(dto.getName());
                info.put("user", userDto);
            }

        } else {
            response.setCodeStatus(Response.Status.UNAUTHORIZED.toString());
            response.setMessage("Usuario o contraseña incorrectos");
        }

        response.setInformation(info);
        return Response.status(valid ? Response.Status.OK : Response.Status.UNAUTHORIZED)
                .entity(response)
                .build();
    }

    @GET
    @Path("/all")
    @Operation(summary = "Obtener todos los usuarios", description = "Devuelve la lista de todos los usuarios")
    public Response getAllUsers() {
        List<UserDTO> users = userServiceImpl.getAll();

        GenericResponse response = new GenericResponse();
        response.setCodeStatus(Response.Status.OK.toString());
        response.setMessage("Lista de usuarios");
        Map<String, Object> info = new HashMap<>();
        info.put("users", users);
        response.setInformation(info);

        return Response.ok(response).build();
    }
}
