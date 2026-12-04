package tn.univ.xml;

import tn.univ.dao.ObjetDAO;
import tn.univ.model.Objet;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.XMLConstants;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import javax.xml.validation.SchemaFactory;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import java.io.File;
import java.util.List;

public class ObjetXmlService {

    private static final String FICHIER_XML =
            "src/main/resources/objets.xml";

    private static final String FICHIER_XSD =
            "src/main/resources/objets.xsd";

    // Générer le fichier XML à partir de SQLite
    public void exporterObjets() {
        try {
            ObjetDAO dao = new ObjetDAO();
            List<Objet> objets = dao.listerTous();

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.newDocument();

            Element racine = document.createElement("objets");
            document.appendChild(racine);

            for (Objet objet : objets) {
                Element elementObjet =
                        document.createElement("objet");

                ajouterElement(document, elementObjet,
                        "id", String.valueOf(objet.getId()));

                ajouterElement(document, elementObjet,
                        "nom", objet.getNom());

                ajouterElement(document, elementObjet,
                        "categorie", objet.getCategorie());

                ajouterElement(document, elementObjet,
                        "lieu", objet.getLieu());

                ajouterElement(document, elementObjet,
                        "dateDeclaration", objet.getDateDeclaration());

                ajouterElement(document, elementObjet,
                        "statut", objet.getStatut());

                ajouterElement(document, elementObjet,
                        "description", objet.getDescription());

                racine.appendChild(elementObjet);
            }

            File fichier = new File(FICHIER_XML);
            File dossier = fichier.getParentFile();

            if (dossier != null) {
                dossier.mkdirs();
            }

            TransformerFactory transformerFactory =
                    TransformerFactory.newInstance();

            Transformer transformer =
                    transformerFactory.newTransformer();

            transformer.setOutputProperty(
                    OutputKeys.INDENT, "yes");

            transformer.setOutputProperty(
                    OutputKeys.ENCODING, "UTF-8");

            transformer.transform(
                    new DOMSource(document),
                    new StreamResult(fichier));

            System.out.println(
                    "Export XML reussi : " + objets.size()
                            + " objet(s) exporte(s).");

        } catch (Exception e) {
            System.out.println(
                    "Erreur lors de l'export XML : " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Ajouter un élément XML
    private void ajouterElement(
            Document document,
            Element parent,
            String nom,
            String valeur) {

        Element element = document.createElement(nom);

        element.setTextContent(
                valeur == null ? "" : valeur);

        parent.appendChild(element);
    }

    // Rechercher les objets par statut avec XPath
    public void rechercherParStatut(String statut) {
        try {
            if (!"PERDU".equals(statut)
                    && !"TROUVE".equals(statut)) {

                System.out.println("Statut invalide !");
                return;
            }

            DocumentBuilderFactory factory =
                    DocumentBuilderFactory.newInstance();

            factory.setFeature(
                    XMLConstants.FEATURE_SECURE_PROCESSING, true);

            DocumentBuilder builder =
                    factory.newDocumentBuilder();

            Document document =
                    builder.parse(new File(FICHIER_XML));

            XPath xpath =
                    XPathFactory.newInstance().newXPath();

            String expression =
                    "/objets/objet[statut='" + statut + "']";

            NodeList resultats = (NodeList) xpath.evaluate(
                    expression, document, XPathConstants.NODESET);

            System.out.println(
                    "Objets avec le statut : " + statut);

            System.out.println("--------------------------------");

            if (resultats.getLength() == 0) {
                System.out.println("Aucun objet trouve.");
            }

            for (int i = 0; i < resultats.getLength(); i++) {
                Element objet =
                        (Element) resultats.item(i);

                System.out.println("ID : "
                        + lireValeur(objet, "id"));

                System.out.println("Nom : "
                        + lireValeur(objet, "nom"));

                System.out.println("Lieu : "
                        + lireValeur(objet, "lieu"));

                System.out.println("Statut : "
                        + lireValeur(objet, "statut"));

                System.out.println();
            }

        } catch (Exception e) {
            System.out.println(
                    "Erreur XML/XPath : " + e.getMessage());
        }
    }

    // Lire la valeur d'un élément
    private String lireValeur(Element parent, String nom) {
        NodeList liste = parent.getElementsByTagName(nom);

        if (liste.getLength() == 0) {
            return "";
        }

        return liste.item(0).getTextContent();
    }

    // Valider le XML avec le schéma XSD
    public void validerXML() {
        try {
            SchemaFactory schemaFactory =
                    SchemaFactory.newInstance(
                            XMLConstants.W3C_XML_SCHEMA_NS_URI);

            schemaFactory.setFeature(
                    XMLConstants.FEATURE_SECURE_PROCESSING, true);

            Schema schema = schemaFactory.newSchema(
                    new File(FICHIER_XSD));

            var validateur = schema.newValidator();

            validateur.validate(
                    new StreamSource(new File(FICHIER_XML)));

            System.out.println("Validation XSD reussie !");
            System.out.println("Le fichier XML est valide.");

        } catch (Exception e) {
            System.out.println(
                    "Erreur de validation XML/XSD : "
                            + e.getMessage());
        }
    }
}
