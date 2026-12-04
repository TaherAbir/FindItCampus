package tn.univ.soap;

import tn.univ.model.Objet;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import java.util.List;

@WebService(
        name = "ObjetSoapService",
        targetNamespace = "http://soap.univ.tn/"
)
public interface ObjetSoapInterface {

    @WebMethod(operationName = "listerObjets")
    List<Objet> listerObjets();

    @WebMethod(operationName = "ajouterObjet")
    String ajouterObjet(
            @WebParam(name = "nom") String nom,
            @WebParam(name = "categorie") String categorie,
            @WebParam(name = "lieu") String lieu,
            @WebParam(name = "dateDeclaration") String dateDeclaration,
            @WebParam(name = "statut") String statut,
            @WebParam(name = "description") String description
    );

    @WebMethod(operationName = "supprimerObjet")
    String supprimerObjet(@WebParam(name = "id") int id);
}
