package com.nelys.pizza.resource;

import com.nelys.pizza.bussines.dto.BranchDTO;
import com.nelys.pizza.bussines.service.impl.BranchServiceImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@ApplicationScoped
@Path("/branch")
@Produces(MediaType.APPLICATION_JSON)
public class BranchResource {

    @Inject
    BranchServiceImpl branchService;

    @GET
    @Path("/list")
    public Response listBranches() {
        List<BranchDTO> branches = branchService.findAll();
        return Response.ok(branches).build();
    }
}
