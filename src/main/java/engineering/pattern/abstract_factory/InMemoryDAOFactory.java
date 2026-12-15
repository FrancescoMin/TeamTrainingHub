package engineering.pattern.abstract_factory;

import engineering.dao.*;

public class InMemoryDAOFactory extends DAOFactory {

    InMemoryDAOFactory() {
        // Costruttore package-private: istanziabile solo da DAOFactory
    }

    @Override
    public UtenteDAO createUtenteDAO() {
        return new UtenteDAOInMemory();
    }

    @Override
    public AllenamentoDAO createAllenamentoDAO() {
        return new AllenamentoDAOInMemory();
    }

    @Override
    public SquadraDAO createSquadraDAO() {
        return new SquadraDAOInMemory();
    }
}
