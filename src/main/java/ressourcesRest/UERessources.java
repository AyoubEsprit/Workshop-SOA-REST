package ressourcesRest;

import entities.UniteEnseignement;
import metiers.UniteEnseignementBusiness;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@Path("UE")
@Produces(MediaType.APPLICATION_JSON)
public class UERessources {

    private static final UniteEnseignementBusiness ueBusiness = new UniteEnseignementBusiness();


    @POST
    @filtres.Secured          // ← sécurité activée uniquement ici
    @Consumes(MediaType.APPLICATION_XML)
    public Response ajouterUE(UniteEnseignement ue) {
        if (ueBusiness.addUniteEnseignement(ue)) {
            return Response.status(Response.Status.CREATED)
                    .entity(ueBusiness.getListeUE())
                    .build();
        }
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"message\":\"Erreur lors de l’ajout.\"}")
                .build();
    }

    @GET
    @Path("/interoperabilite/{code}")
    public Response getUEByCodeInterop(@PathParam("code") int code) {
        UniteEnseignement ue = ueBusiness.getUEByCode(code);
        if (ue == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"message\":\"Aucune UE pour le code " + code + "\"}")
                    .build();
        }
        return Response.ok(ue).build();
    }


    @GET
    public Response getUEs(@QueryParam("semestre") Integer semestre,
                           @QueryParam("code") Integer code) {

        List<UniteEnseignement> listeUE = new ArrayList<>();

        if (code != null && code > 0) {
            UniteEnseignement ue = ueBusiness.getUEByCode(code);
            if (ue != null) listeUE.add(ue);
        } else if (semestre != null && semestre > 0) {
            listeUE = ueBusiness.getUEBySemestre(semestre);
        } else {
            listeUE = ueBusiness.getListeUE();
        }

        if (listeUE == null) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"message\":\"Erreur interne.\"}")
                    .build();
        }
        if (listeUE.isEmpty()) {
            return Response.status(Response.Status.NO_CONTENT).build();
        }

        return Response.ok(listeUE).build();
    }

    @DELETE
    @Path("{code}")
    @filtres.Secured
    public Response deleteUE(@PathParam("code") int code) {
        if (ueBusiness.deleteUniteEnseignement(code)) {
            return Response.ok("{\"message\":\"UE supprimée.\"}").build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"message\":\"UE introuvable.\"}")
                .build();
    }


    @PUT
    @Path("{code}")
    @filtres.Secured
    @Consumes(MediaType.APPLICATION_XML)
    public Response updateUE(@PathParam("code") int code, UniteEnseignement ue) {
        if (ueBusiness.updateUniteEnseignement(code, ue)) {
            return Response.ok(ueBusiness.getListeUE()).build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("{\"message\":\"UE non trouvée.\"}")
                .build();
    }
}
