package graphql;

import com.coxautodev.graphql.tools.GraphQLMutationResolver;
import entities.Module;
import entities.UniteEnseignement;
import graphql.schema.DataFetcher;
import graphql.schema.idl.RuntimeWiring.Builder;
import repository.ModuleBusiness;
import repository.UniteEnseignementBusiness;

public class Mutation implements GraphQLMutationResolver {

    private ModuleBusiness moduleBusiness;
    private UniteEnseignementBusiness ueBusiness;

    public Mutation(ModuleBusiness moduleBusiness, UniteEnseignementBusiness ueBusiness) {
        this.moduleBusiness = moduleBusiness;
        this.ueBusiness = ueBusiness;
    }

    public DataFetcher<Boolean> createModule() {
        return environment -> {
            Object input = environment.getArgument("moduleInput");
            // Cast and map input to Module
            // Assuming input is a Map here, manually map fields:
            var map = (java.util.Map<String, Object>) input;
            String matricule = (String) map.get("matricule");
            String nom = (String) map.get("nom");
            int coefficient = (int) map.get("coefficient");
            int volumeHoraire = (int) map.get("volumeHoraire");
            String typeStr = (String) map.get("type");
            int uniteCode = (int) map.get("uniteCode");
            Module.TypeModule type = Module.TypeModule.valueOf(typeStr);
            UniteEnseignement ue = ueBusiness.getUEByCode(uniteCode);
            Module module = new Module(matricule, nom, coefficient, volumeHoraire, type, ue);
            return moduleBusiness.addModule(module);
        };
    }

    public DataFetcher<Boolean> updateModule() {
        return environment -> {
            String matricule = environment.getArgument("matricule");
            java.util.Map<String,Object> map = environment.getArgument("moduleInput");
            String nom = (String) map.get("nom");
            int coefficient = (int) map.get("coefficient");
            int volumeHoraire = (int) map.get("volumeHoraire");
            String typeStr = (String) map.get("type");
            int uniteCode = (int) map.get("uniteCode");
            Module.TypeModule type = Module.TypeModule.valueOf(typeStr);
            UniteEnseignement ue = ueBusiness.getUEByCode(uniteCode);
            Module updatedModule = new Module(matricule, nom, coefficient, volumeHoraire, type, ue);
            return moduleBusiness.updateModule(matricule, updatedModule);
        };
    }

    public DataFetcher<Boolean> deleteModule() {
        return environment -> {
            String matricule = environment.getArgument("matricule");
            return moduleBusiness.deleteModule(matricule);
        };
    }

    public DataFetcher<Boolean> createUniteEnseignement() {
        return environment -> {
            java.util.Map<String,Object> map = environment.getArgument("ueInput");
            int code = (int) map.get("code");
            String domaine = (String) map.get("domaine");
            String responsable = (String) map.get("responsable");
            int credits = (int) map.get("credits");
            int semestre = (int) map.get("semestre");
            UniteEnseignement ue = new UniteEnseignement(code, domaine, responsable, credits, semestre);
            return ueBusiness.addUniteEnseignement(ue);
        };
    }

    public DataFetcher<Boolean> updateUniteEnseignement() {
        return environment -> {
            int code = environment.getArgument("code");
            java.util.Map<String,Object> map = environment.getArgument("ueInput");
            String domaine = (String) map.get("domaine");
            String responsable = (String) map.get("responsable");
            int credits = (int) map.get("credits");
            int semestre = (int) map.get("semestre");
            UniteEnseignement updatedUE = new UniteEnseignement(code, domaine, responsable, credits, semestre);
            return ueBusiness.updateUniteEnseignement(code, updatedUE);
        };
    }

    public DataFetcher<Boolean> deleteUniteEnseignement() {
        return environment -> {
            int code = environment.getArgument("code");
            return ueBusiness.deleteUniteEnseignement(code);
        };
    }

    // Wiring
    public void addWiring(Builder runtimeWiringBuilder) {
        runtimeWiringBuilder
                .type("Mutation", typeWiring -> typeWiring
                        .dataFetcher("createModule", createModule())
                        .dataFetcher("updateModule", updateModule())
                        .dataFetcher("deleteModule", deleteModule())
                        .dataFetcher("createUniteEnseignement", createUniteEnseignement())
                        .dataFetcher("updateUniteEnseignement", updateUniteEnseignement())
                        .dataFetcher("deleteUniteEnseignement", deleteUniteEnseignement())
                );
    }
}
