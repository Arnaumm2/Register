package edu.upc.dsa.services;


import edu.upc.dsa.SistemaManager;
import edu.upc.dsa.SistemaManagerImpl;
import edu.upc.dsa.models.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;


@Api(value = "/Operaciones", description = "Endpoint to SistemaGestion Service")
@Path("/Operaciones")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class SistemaGestionService {

    private SistemaManager sistemaManager;

    public SistemaGestionService() {
        this.sistemaManager = SistemaManagerImpl.getInstance();
        System.out.println("✅ SistemaGestionService carregat correctament!");
    }

    @POST
    @ApiOperation(value = "Registrar nou usuari", notes = "Crea un nou usuari amb email, password, nom i cognom")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Usuari creat correctament", response = User.class),
            @ApiResponse(code = 400, message = "Falten camps obligatoris"),
            @ApiResponse(code = 409, message = "Ja existeix un usuari amb aquest correu"),
            @ApiResponse(code = 500, message = "Error intern del servidor")
    })
    @Path("/usuaris")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response registrarUsuari(User user) {
        if (user == null ||
                user.getEmail() == null || user.getEmail().trim().isEmpty() ||
                user.getPassword() == null || user.getPassword().trim().isEmpty() ||
                user.getNom() == null || user.getNom().trim().isEmpty() ||
                user.getCognom() == null || user.getCognom().trim().isEmpty()) {
            return Response.status(400).entity("Falten camps obligatoris").build();
        }

        try {
            // Comprovar duplicats
            User existent = ((SistemaManagerImpl) sistemaManager).getUsuariByEmail(user.getEmail());
            if (existent != null) {
                return Response.status(409)
                        .entity("Ja existeix un usuari amb aquest correu electrònic")
                        .build();
            }

            sistemaManager.registrarUsuari(user);
            return Response.status(201).entity(user).build();

        } catch (Exception e) {
            return Response.status(500).entity("Error intern: " + e.getMessage()).build();
        }
    }
}