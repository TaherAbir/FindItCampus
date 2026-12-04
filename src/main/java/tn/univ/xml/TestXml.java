package tn.univ.xml;

public class TestXml {

    public static void main(String[] args) {

        ObjetXmlService service = new ObjetXmlService();

        System.out.println("===== TEST XML, XPATH ET XSD =====");

        // 1. Exporter les donnees de SQLite vers XML
        System.out.println("\n--- 1. Export SQLite vers XML ---");
        service.exporterObjets();

        // 2. Rechercher les objets perdus
        System.out.println("\n--- 2. Recherche des objets perdus ---");
        service.rechercherParStatut("PERDU");

        // 3. Rechercher les objets trouves
        System.out.println("\n--- 3. Recherche des objets trouves ---");
        service.rechercherParStatut("TROUVE");

        // 4. Valider le fichier XML avec XSD
        System.out.println("\n--- 4. Validation XML avec XSD ---");
        service.validerXML();

        System.out.println("\n===== FIN DU TEST =====");
    }
}
