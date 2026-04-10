package mamonova.com.jettyjerseytask.jersey;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

@Provider
public class ValidationFilter implements ContainerRequestFilter {
    @Override
    public void filter(ContainerRequestContext ctx) throws IOException {
        InputStream stream = ctx.getEntityStream();
        byte[] body = stream.readAllBytes();
        String bodyStr = new String(body).trim();
        System.out.println("[" + ctx.getMethod() + "] " + ctx.getUriInfo().getPath() + " | body: " + bodyStr);
        ctx.setEntityStream(new ByteArrayInputStream(body));
    }
}
