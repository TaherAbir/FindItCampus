package tn.univ.rest;

import tn.univ.dao.ObjetDAO;
import tn.univ.model.Objet;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/objets")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ObjetResource {

    private final ObjetDAO dao = new ObjetDAO();

    @GET
    public List<Objet> lister() {
        return dao.listerTous();
    }

    @POST
    public Response ajouter(Objet objet) {
        if (objet == null
                || objet.getNom() == null || objet.getNom().isBlank()
                || objet.getCategorie() == null || objet.getCategorie().isBlank()
                || objet.getLieu() == null || objet.getLieu().isBlank()
                || objet.getDateDeclaration() == null || objet.getDateDeclaration().isBlank()
                || objet.getStatut() == null
                || !(objet.getStatut().equals("PERDU")
                || objet.getStatut().equals("TROUVE"))) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("{\"erreur\":\"Donnees invalides\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        boolean ok = dao.ajouter(objet);

        if (ok) {
            return Response.status(Response.Status.CREATED)
                    .entity("{\"message\":\"Objet ajoute avec succes\"}")
                    .type(MediaType.APPLICATION_JSON)
                    .build();
        }

        return Response.serverError()
                .entity("{\"erreur\":\"Impossible d'ajouter l'objet\"}")
                .type(MediaType.APPLICATION_JSON)
                .build();
    }

    @DELETE
    @Path("/{id}")
    public Response supprimer(@PathParam("id") int id) {
        if (id <= 0) {
            return Response.status(Response.Status.BAD_REQUEST).build();
        }

        boolean ok = dao.supprimer(id);

        if (ok) {
            return Response.noContent().build();
        }

        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"erreur\":\"Objet introuvable\"}")
                .type(MediaType.APPLICATION_JSON)
                .build();
    }
}
