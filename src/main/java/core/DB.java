package core;

import java.sql.*;
import org.flywaydb.core.Flyway;

public final class DB {

    private static final String URL = System.getProperty(
            "shoestore.db",
            "jdbc:derby:" + System.getProperty("user.home")
                    + "/shoestoredb-v2;create=true"
    );

    private DB() {
        Flyway flyway = new Flyway();
        flyway.setDataSource(URL, null, null);
        flyway.setLocations("db/migrations");
        flyway.migrate();
    }

    private static class Holder {
        static final DB INSTANCE = new DB();
    }

    public static DB getInstance() {
        return Holder.INSTANCE;
    }

    public Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}