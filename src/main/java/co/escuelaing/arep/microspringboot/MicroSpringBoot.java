package co.escuelaing.arep.microspringboot;

import java.io.IOException;
import java.net.URISyntaxException;

import co.escuelaing.arep.microspringboot.httpserver.HttpServer;

/**
 *
 * @author juan.medina-r
 */
public class MicroSpringBoot {

    public static void main(String[] args) throws IOException, URISyntaxException {
        System.out.println("Starting MicroSpringBoot:");
        HttpServer.runServer(args);
    }
}
