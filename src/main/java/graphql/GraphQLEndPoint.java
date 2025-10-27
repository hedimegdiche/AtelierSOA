package graphql;

import com.coxautodev.graphql.tools.SchemaParser;
import graphql.schema.GraphQLSchema;
import graphql.servlet.SimpleGraphQLServlet;
import repository.ModuleBusiness;
import repository.UniteEnseignementBusiness;

import javax.servlet.annotation.WebServlet;

@WebServlet(urlPatterns = "/graphql")
public class GraphQLEndPoint extends SimpleGraphQLServlet {

    public GraphQLEndPoint() {
        super(buildSchema());
    }

    private static GraphQLSchema buildSchema() {
        ModuleBusiness moduleBusiness = new ModuleBusiness();
        UniteEnseignementBusiness ueBusiness = new UniteEnseignementBusiness();

        // Instantiate your own QueryGraph and MutationGraph classes passing the business classes
        Query queryResolver = new Query(moduleBusiness, ueBusiness);
        Mutation mutationResolver = new Mutation(moduleBusiness, ueBusiness);

        return SchemaParser.newParser()
                .file("schema.graphqls")  // This file should be placed in src/main/resources
                .resolvers(queryResolver, mutationResolver)
                .build()
                .makeExecutableSchema();
    }
}
