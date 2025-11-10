package volando.ServCentral;
import javax.xml.ws.Endpoint;
public class MainServidor {
    public static void main(String[] args) {
        String url = "http://localhost:8080/ws/hola";
        System.out.println("Publicando servicio en: " + url);
        Endpoint.publish(url, new HolaService());
        System.out.println("Servidor listo. Probá abrir: " + url + "?wsdl");
    }
}

