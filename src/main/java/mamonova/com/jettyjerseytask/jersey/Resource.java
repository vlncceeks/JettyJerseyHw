package mamonova.com.jettyjerseytask.jersey;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import mamonova.com.jettyjerseytask.service.TestService;

@Path("values")
public class Resource {
    private final TestService service;
    public Resource() {
        this.service = new TestService();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public String values() {
        return service.getAll();
    }

    @GET
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public String value(@PathParam("id") int id) {
        return service.get(id);
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public String addValue(String value) {
        return service.add(value);
    }
}
