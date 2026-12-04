package tn.univ.config;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.jackson.JacksonFeature;
import org.glassfish.jersey.server.ResourceConfig;

import java.io.IOException;
import java.net.URI;

public class RestServer {

    public static final String BASE_URI = "http://localhost:8080/api/";

    public static HttpServer startServer() {
        ResourceConfig config = new ResourceConfig()
                .packages("tn.univ.rest")
                .register(JacksonFeature.class);

        return GrizzlyHttpServerFactory.createHttpServer(
                URI.create(BASE_URI), config
        );
    }

    public static void main(String[] args) throws IOException {
        HttpServer server = startServer();
        System.out.println("Serveur REST demarre !");
        System.out.println("URL : " + BASE_URI + "objets");
        System.out.println("Appuie sur Ctrl+C pour arreter le serveur.");
        System.in.read();
        server.shutdownNow();
    }
}
