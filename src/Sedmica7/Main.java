package Sedmica7;
import com.mongodb.client.MongoDatabase;
public class Main {
    public static void main(String[] args) {
        MongoDatabase database = MongoDBConnection.connect();
        if (database == null) {
            return;
        }
        StudentDAO studentDAO = new StudentDAO(database);
        // CREATE
        String id=studentDAO.dodajStudenta(
                "Adnan",
                "Mujic",
                2,
                "IT i racunarstvo"
        );
        // READ
        System.out.println("\n--- SVI STUDENTI ---");
        studentDAO.prikaziSveStudente();
        //UPDATE
        studentDAO.azurirajStudenta(id, "Adnan", "Mujic", 3);
        studentDAO.prikaziStudenta(id);
        //DELETE
        studentDAO.obrisiStudenta(id);
        studentDAO.prikaziSveStudente();
        MongoDBConnection.disconnect();
    }
}