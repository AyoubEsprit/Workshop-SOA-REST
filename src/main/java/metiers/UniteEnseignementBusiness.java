package metiers;

import entities.UniteEnseignement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Classe métier pour la gestion des Unités d’Enseignement (UE).
 * Fournit des méthodes CRUD simples sur une liste statique simulant une base de données.
 */
public class UniteEnseignementBusiness {

    // ===============================
    // Données simulées (Base statique)
    // ===============================
    private static final List<UniteEnseignement> unitesEnseignement = new ArrayList<>();

    static {
        // Initialisation avec des données d’exemple
        unitesEnseignement.add(new UniteEnseignement(1, "Informatique", "Mme Maroua Douiri", 6, 1));
        unitesEnseignement.add(new UniteEnseignement(2, "Mathématiques", "Mme Ines ElMejid", 5, 1));
        unitesEnseignement.add(new UniteEnseignement(3, "Physique", "Mme Sarra Abidi", 4, 2));
        unitesEnseignement.add(new UniteEnseignement(4, "Infographie", "Mme Oumeima Ibnelfkih", 3, 1));
        unitesEnseignement.add(new UniteEnseignement(5, "Chimie", "M. Mohamed Amine Chebbi", 4, 2));
    }

    // Constructeur par défaut
    public UniteEnseignementBusiness() {}

    // ===============================
    // Méthodes CRUD
    // ===============================

    /**
     * Récupère une UE par son code unique.
     */
    public static UniteEnseignement getUEByCode(int code) {
        for (UniteEnseignement ue : unitesEnseignement) {
            if (ue.getCode() == code) {
                return ue;
            }
        }
        return null;
    }

    /**
     * Ajoute une nouvelle unité d’enseignement à la liste.
     */
    public boolean addUniteEnseignement(UniteEnseignement ue) {
        return unitesEnseignement.add(ue);
    }

    /**
     * Récupère la liste des UE selon un domaine donné (insensible à la casse).
     */
    public List<UniteEnseignement> getUEByDomaine(String domaine) {
        List<UniteEnseignement> liste = new ArrayList<>();
        for (UniteEnseignement ue : unitesEnseignement) {
            if (ue.getDomaine().equalsIgnoreCase(domaine)) {
                liste.add(ue);
            }
        }
        return liste;
    }

    /**
     * Récupère la liste des UE d’un semestre donné.
     */
    public List<UniteEnseignement> getUEBySemestre(int semestre) {
        List<UniteEnseignement> liste = new ArrayList<>();
        for (UniteEnseignement ue : unitesEnseignement) {
            if (ue.getSemestre() == semestre) {
                liste.add(ue);
            }
        }
        return liste;
    }

    /**
     * Supprime une UE par son code.
     */
    public boolean deleteUniteEnseignement(int code) {
        Iterator<UniteEnseignement> iterator = unitesEnseignement.iterator();
        while (iterator.hasNext()) {
            UniteEnseignement ue = iterator.next();
            if (ue.getCode() == code) {
                iterator.remove();
                return true;
            }
        }
        return false;
    }

    /**
     * Met à jour une UE existante selon son code.
     */
    public boolean updateUniteEnseignement(int code, UniteEnseignement updatedUE) {
        for (int i = 0; i < unitesEnseignement.size(); i++) {
            if (unitesEnseignement.get(i).getCode() == code) {
                unitesEnseignement.set(i, updatedUE);
                return true;
            }
        }
        return false;
    }

    /**
     * Retourne la liste complète des UE.
     */
    public List<UniteEnseignement> getListeUE() {
        return new ArrayList<>(unitesEnseignement); // copie défensive
    }
}
