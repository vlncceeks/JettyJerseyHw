package mamonova.com.jettyjerseytask.jersey;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mamonova.com.jettyjerseytask.dto.request.AddValueRequest;
import mamonova.com.jettyjerseytask.service.TestService;

@Path("values")
public class Resource {
    private final TestService service;
    public Resource() {
        this.service = new TestService();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response values() {
        return Response.status(Response.Status.OK)
                .entity(service.getAll())
                .build();
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response value(@PathParam("id") int id) {
        return Response.status(Response.Status.OK)
                .entity(service.get(id))
                .build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addValue(AddValueRequest req) {
        return Response.status(Response.Status.CREATED)
                .entity(service.add(req))
                .build();
    }
}
