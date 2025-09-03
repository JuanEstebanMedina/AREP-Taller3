package co.escuelaing.arep.microspringboot;

import java.io.IOException;
import java.net.URISyntaxException;

import co.escuelaing.arep.microspringboot.httpserver.HttpServer;

/**
 *
 * @author juan.medina-r
 */
public class MicroSpringBoot {
    
    private static int port = 35000;

    public static void main(String[] args) throws IOException, URISyntaxException {
        System.out.println("Starting MicroSpringBoot:");
        HttpServer.runServer(port);
    }
}
