package ressourcesRest;

import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@Path("UE")
public class UERessources {

    public static UniteEnseignementBusiness ueBusiness = new UniteEnseignementBusiness();

    // -------------------------
    // Ajouter une UE
    // -------------------------
    @POST
    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_JSON)
    public Response ajouterUE(UniteEnseignement ue) {
        if (ueBusiness.addUniteEnseignement(ue)) {
            return Response.status(Response.Status.CREATED)
                    .entity(ueBusiness.getListeUE())
                    .build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
    }

    // -------------------------
    // Récupérer UEs : tous, par semestre ou par code
    // -------------------------
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUEs(@QueryParam("semestre") Integer semestre,
                           @QueryParam("code") Integer code) {

        List<UniteEnseignement> listeUE = new ArrayList<>();

        if (code != null && code > 0) {
            UniteEnseignement ue = ueBusiness.getUEByCode(code);
            if (ue != null) {
                listeUE.add(ue);
            }
        } else if (semestre != null && semestre > 0) {
            listeUE = ueBusiness.getUEBySemestre(semestre);
        } else {
            listeUE = ueBusiness.getListeUE();
        }

        if (listeUE == null) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
        }
        if (listeUE.isEmpty()) {
            return Response.status(Response.Status.NO_CONTENT).build();
        }

        return Response.status(Response.Status.OK).entity(listeUE).build();
    }

    // -------------------------
    // Supprimer une UE
    // -------------------------
    @DELETE
    @Path("{code}")
    public Response deleteUE(@PathParam("code") int code) {
        if (ueBusiness.deleteUniteEnseignement(code)) {
            return Response.status(Response.Status.OK).build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }

    // -------------------------
    // Mettre à jour une UE
    // -------------------------
    @PUT
    @Path("{code}")
    @Consumes(MediaType.APPLICATION_XML)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateUE(@PathParam("code") int code, UniteEnseignement ue) {
        if (ueBusiness.updateUniteEnseignement(code, ue)) {
            return Response.status(Response.Status.OK)
                    .entity(ueBusiness.getListeUE())
                    .build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }


}
