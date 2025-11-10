package com.servidorcentral;

import javax.xml.ws.Endpoint;
import com.servidorcentral.ws.HelloService;

public class Main {
    public static void main(String[] args) {
        String url = "http://localhost:8080/ws/hello";
        Endpoint.publish(url, new HelloService());
        System.out.println("JAX-WS endpoint published at: " + url);
        System.out.println("Press CTRL+C to stop.");
    }
}
