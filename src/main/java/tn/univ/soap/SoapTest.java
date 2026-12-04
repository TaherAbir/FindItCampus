package tn.univ.soap;

import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.URL;

public class SoapTest {

    public static void main(String[] args) throws Exception {

        URL wsdlURL = new URL(
                "http://localhost:8081/soap/objets?wsdl"
        );

        QName serviceName = new QName(
                "http://soap.univ.tn/",
                "ObjetSoapService"
        );

        QName portName = new QName(
                "http://soap.univ.tn/",
                "ObjetSoapServicePort"
        );

        Service service = Service.create(wsdlURL, serviceName);

        ObjetSoapInterface soap = service.getPort(
                portName,
                ObjetSoapInterface.class
        );

        // 4. Trouver le sac de test et le supprimer
        System.out.println("\n4. Suppression de l'objet de test :");

        int idASupprimer = 0;

        for (var objet : soap.listerObjets()) {
            if ("Sac de test SOAP".equals(objet.getNom())) {
                idASupprimer = objet.getId();
                break;
            }
        }

        if (idASupprimer > 0) {
            String resultatSuppression =
                    soap.supprimerObjet(idASupprimer);

            System.out.println(resultatSuppression);
        } else {
            System.out.println("Objet de test introuvable");
        }

        // 5. Vérifier la liste finale
        System.out.println("\n5. Liste finale :");

        soap.listerObjets().forEach(objet ->
                System.out.println(
                        "ID : " + objet.getId()
                                + " | Nom : " + objet.getNom()
                                + " | Statut : " + objet.getStatut()
                )
        );


        System.out.println("=== TEST DU SERVICE SOAP ===");

        // 1. Afficher les objets existants
        System.out.println("\n1. Liste initiale :");
        soap.listerObjets().forEach(objet ->
                System.out.println(
                        "ID : " + objet.getId()
                                + " | Nom : " + objet.getNom()
                                + " | Statut : " + objet.getStatut()
                )
        );

        // 2. Ajouter un objet de test
        System.out.println("\n2. Ajout d'un objet :");

        String resultatAjout = soap.ajouterObjet(
                "Sac de test SOAP",
                "Accessoire",
                "Salle informatique",
                "2026-12-04",
                "TROUVE",
                "Objet ajoute pour tester le service SOAP"
        );

        System.out.println(resultatAjout);

        // 3. Afficher la liste après l'ajout
        System.out.println("\n3. Liste apres l'ajout :");
        soap.listerObjets().forEach(objet ->
                System.out.println(
                        "ID : " + objet.getId()
                                + " | Nom : " + objet.getNom()
                                + " | Statut : " + objet.getStatut()
                )
        );
    }

}
