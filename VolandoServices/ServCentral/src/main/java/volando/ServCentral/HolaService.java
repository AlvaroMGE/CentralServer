package volando.ServCentral;

import javax.jws.WebMethod;
import javax.jws.WebService;

@WebService
public class HolaService {
    @WebMethod
    public String saludar(String nombre) {
        return "Hola " + nombre + ", el servidor central está funcionando correctamente.";
    }
}