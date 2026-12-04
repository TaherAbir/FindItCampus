package tn.univ.soap;

import tn.univ.dao.ObjetDAO;
import tn.univ.model.Objet;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService(
        serviceName = "ObjetSoapService",
        targetNamespace = "http://soap.univ.tn/"
)
public class ObjetSoapService {

    private final ObjetDAO dao = new ObjetDAO();

    @WebMethod(operationName = "listerObjets")
    public List<Objet> listerObjets() {
        return dao.listerTous();
    }

    @WebMethod(operationName = "ajouterObjet")
    public String ajouterObjet(
            @WebParam(name = "nom") String nom,
            @WebParam(name = "categorie") String categorie,
            @WebParam(name = "lieu") String lieu,
            @WebParam(name = "dateDeclaration") String dateDeclaration,
            @WebParam(name = "statut") String statut,
            @WebParam(name = "description") String description) {

        if (nom == null || nom.isBlank()
                || categorie == null || categorie.isBlank()
                || lieu == null || lieu.isBlank()
                || dateDeclaration == null || dateDeclaration.isBlank()
                || statut == null
                || !(statut.equals("PERDU") || statut.equals("TROUVE"))) {
            return "Erreur : donnees invalides";
        }

        Objet objet = new Objet(
                0, nom, categorie, lieu,
                dateDeclaration, statut, description
        );

        if (dao.ajouter(objet)) {
            return "Objet ajoute avec succes";
        }

        return "Erreur : impossible d'ajouter l'objet";
    }

    @WebMethod(operationName = "supprimerObjet")
    public String supprimerObjet(@WebParam(name = "id") int id) {
        if (id <= 0) {
            return "Erreur : identifiant invalide";
        }

        if (dao.supprimer(id)) {
            return "Objet supprime avec succes";
        }

        return "Erreur : objet introuvable";
    }
}
