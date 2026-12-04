package tn.univ.soap;

import jakarta.xml.ws.Endpoint;

public class SoapServer {

    public static void main(String[] args) {
        String url = "http://localhost:8081/soap/objets";

        Endpoint.publish(url, new ObjetSoapService());

        System.out.println("Serveur SOAP demarre !");
        System.out.println("Adresse : " + url);
        System.out.println("WSDL : " + url + "?wsdl");
    }
}
