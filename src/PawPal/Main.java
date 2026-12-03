package PawPal;

import com.mongodb.client.MongoDatabase;

public class Main {
public static void main(String[] args) {
    MongoDatabase db= MongoDBConnection.getDatabase();
    DogDAO dao = new DogDAO();
    System.out.println("Broj pasa prije upisa: " + dao.ispisi_svih_cuka().size());

  // dao.dodaj_cuku(new Dog(null, "Test", 4, "Labrador", "U skloništu", "Veliki"));
    for (Dog d : dao.ispisi_svih_cuka()) {
        System.out.println(d.getID() + " | " + d.getIme() + " | " + d.getDob()
                + " | " + d.getPasmina() + " | " + d.getStatus() + " | " + d.getVelicina());
    }
}
}

