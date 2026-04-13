package mamonova.com.jettyjerseytask;

import mamonova.com.jettyjerseytask.exception.GlobalExceptionMapper;
import mamonova.com.jettyjerseytask.jersey.LoggingFilter;
import mamonova.com.jettyjerseytask.jersey.Resource;
import org.eclipse.jetty.server.Server;
import org.glassfish.jersey.server.ResourceConfig;
import org.eclipse.jetty.ee10.servlet.ServletContextHandler;
import org.eclipse.jetty.ee10.servlet.ServletHolder;
import org.glassfish.jersey.servlet.ServletContainer;

public class Main {
    public static void main(String[] args) throws Exception {
        Server server = new Server(8080);
        ServletContextHandler context = new ServletContextHandler();
        context.setContextPath("/");

        ResourceConfig config = new ResourceConfig();
        config.register(new Resource());
        config.register(new LoggingFilter());
        config.register(new GlobalExceptionMapper());

        ServletHolder servlet = new ServletHolder(new ServletContainer(config));
        context.addServlet(servlet, "/*");
        server.setHandler(context);

        try {
            server.start();
            server.join();
        } finally {
            server.destroy();
        }
    }
}
