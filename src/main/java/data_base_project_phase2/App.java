package data_base_project_phase2;

import java.util.HashMap;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Map;

public class App {
    public static void main(String[] args) {

        String password = System.getenv("DB_PASSWORD");

        if (password == null) {
            throw new IllegalStateException("Set the DB_PASSWORD environment variable first.");
        }

        Map<String, String> props = new HashMap<>();
        props.put("jakarta.persistence.jdbc.password", password);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("PU", props);
        
    }
}