package graphql;

import entities.Module;
import entities.UniteEnseignement;
import graphql.schema.DataFetcher;
import graphql.schema.idl.RuntimeWiring.Builder;
import repository.ModuleBusiness;
import repository.UniteEnseignementBusiness;
import com.coxautodev.graphql.tools.GraphQLQueryResolver;

import java.util.List;

public class Query implements GraphQLQueryResolver {

    private ModuleBusiness moduleBusiness;
    private UniteEnseignementBusiness ueBusiness;

    public Query(ModuleBusiness moduleBusiness, UniteEnseignementBusiness ueBusiness) {
        this.moduleBusiness = moduleBusiness;
        this.ueBusiness = ueBusiness;
    }

    public DataFetcher<List<Module>> getModules() {
        return dataFetchingEnvironment -> moduleBusiness.getAllModules();
    }

    public DataFetcher<Module> getModuleByMatricule() {
        return dataFetchingEnvironment -> {
            String matricule = dataFetchingEnvironment.getArgument("matricule");
            return moduleBusiness.getModuleByMatricule(matricule);
        };
    }

    public DataFetcher<List<Module>> getModulesByType() {
        return dataFetchingEnvironment -> {
            String typeStr = dataFetchingEnvironment.getArgument("type");
            Module.TypeModule type = Module.TypeModule.valueOf(typeStr);
            return moduleBusiness.getModulesByType(type);
        };
    }

    public DataFetcher<List<Module>> getModulesByUnite() {
        return dataFetchingEnvironment -> {
            Integer uniteCode = dataFetchingEnvironment.getArgument("uniteCode");
            UniteEnseignement ue = ueBusiness.getUEByCode(uniteCode);
            return moduleBusiness.getModulesByUE(ue);
        };
    }

    public DataFetcher<List<UniteEnseignement>> getUnites() {
        return dataFetchingEnvironment -> ueBusiness.getListeUE();
    }

    public DataFetcher<UniteEnseignement> getUniteByCode() {
        return dataFetchingEnvironment -> {
            Integer code = dataFetchingEnvironment.getArgument("code");
            return ueBusiness.getUEByCode(code);
        };
    }

    public DataFetcher<List<UniteEnseignement>> getUnitesByDomaine() {
        return dataFetchingEnvironment -> {
            String domaine = dataFetchingEnvironment.getArgument("domaine");
            return ueBusiness.getUEByDomaine(domaine);
        };
    }

    public DataFetcher<List<UniteEnseignement>> getUnitesBySemestre() {
        return dataFetchingEnvironment -> {
            Integer semestre = dataFetchingEnvironment.getArgument("semestre");
            return ueBusiness.getUEBySemestre(semestre);
        };
    }

    // Wiring method to add to schema runtime wiring
    public void addWiring(Builder runtimeWiringBuilder) {
        runtimeWiringBuilder
                .type("Query", typeWiring -> typeWiring
                        .dataFetcher("modules", getModules())
                        .dataFetcher("moduleByMatricule", getModuleByMatricule())
                        .dataFetcher("modulesByType", getModulesByType())
                        .dataFetcher("modulesByUnite", getModulesByUnite())
                        .dataFetcher("unites", getUnites())
                        .dataFetcher("uniteByCode", getUniteByCode())
                        .dataFetcher("unitesByDomaine", getUnitesByDomaine())
                        .dataFetcher("unitesBySemestre", getUnitesBySemestre())
                );
    }
}
