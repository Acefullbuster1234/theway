package s.service;

import c.model.Operator;
import d.database.OperatorRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.SQLException;

public class OperatorService {
    private final OperatorRepository repo;


    public OperatorService() {
        this.repo = new OperatorRepository();
    }

    //login
    public Operator login(Operator loginRequest) throws SQLException {
        Operator dbOperator = repo.findByUsername(loginRequest.getUsername());
        if (dbOperator != null && BCrypt.checkpw(loginRequest.getPassword(), dbOperator.getPassword())) {
            dbOperator.setPassword(null);
            return dbOperator;
        }
        return null;
    }

    public void logOut(Operator operator) throws SQLException {
        operator.setPassword(null);
    }

}
