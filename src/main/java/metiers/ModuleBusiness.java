package metiers;

import entities.Module;
import entities.UniteEnseignement;

import java.util.ArrayList;
import java.util.List;

public class ModuleBusiness {
    private static List<Module> listeModules = new ArrayList<>();

    // Ajouter un module (vérifie si l'UE existe)
    public boolean addModule(Module module) {
        if (module == null || module.getUniteEnseignement() == null || module.getUniteEnseignement().getCode() <= 0) {
            return false;
        }
        UniteEnseignement ue = UniteEnseignementBusiness.getUEByCode(module.getUniteEnseignement().getCode());
        if (ue != null) {
            module.setUniteEnseignement(ue); // Lie à l'UE existante
            listeModules.add(module);
            return true;
        }
        return false;
    }

    // Récupérer tous les modules
    public List<Module> getAllModules() {
        return new ArrayList<>(listeModules); // Retourne une copie pour sécurité
    }

    // Récupérer un module par matricule
    public Module getModuleByMatricule(String matricule) {
        for (Module m : listeModules) {
            if (m.getMatricule().equals(matricule)) {
                return m;
            }
        }
        return null;
    }

    // Supprimer un module par matricule
    public boolean deleteModule(String matricule) {
        Module m = getModuleByMatricule(matricule);
        if (m != null) {
            listeModules.remove(m);
            return true;
        }
        return false;
    }

    // Mettre à jour un module par matricule
    public boolean updateModule(String matricule, Module updatedModule) {
        Module existing = getModuleByMatricule(matricule);
        if (existing != null) {
            UniteEnseignement ue = UniteEnseignementBusiness.getUEByCode(updatedModule.getUniteEnseignement().getCode());
            if (ue == null) {
                return false;
            }
            existing.setNom(updatedModule.getNom());
            existing.setCoefficient(updatedModule.getCoefficient());
            existing.setVolumeHoraire(updatedModule.getVolumeHoraire());
            existing.setType(updatedModule.getType()); // Utilisation de String
            existing.setUniteEnseignement(ue);
            return true;
        }
        return false;
    }

    // Récupérer les modules par code UE
    public List<Module> getModulesByUE(int codeUE) {
        List<Module> result = new ArrayList<>();
        for (Module m : listeModules) {
            if (m.getUniteEnseignement() != null && m.getUniteEnseignement().getCode() == codeUE) {
                result.add(m);
            }
        }
        return result;
    }
}