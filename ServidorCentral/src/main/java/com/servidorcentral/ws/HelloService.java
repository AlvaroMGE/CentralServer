package com.servidorcentral.ws;

import javax.jws.WebService;

@WebService
public class HelloService {
    public String sayHello(String name) {
        if (name == null || name.isEmpty()) return "Hola";
        return "Hola " + name;
    }
}
