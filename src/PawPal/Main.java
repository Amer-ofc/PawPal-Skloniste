package PawPal;

import com.mongodb.client.MongoDatabase;

public class Main {
    //Napravili smo metodu od standardnog ispisa radi lakseg pregleda i testiranja
   static void ispis(DogDAO dao){
        for (Dog d : dao.ispisi_svih_cuka()) {
            System.out.println(d.getId() + " | " + d.getIme() + " | " + d.getDob()
                    + " | " + d.getPasmina() + " | " + d.getStatus() + " | " + d.getVelicina());
        }
    }
public static void main(String[] args) {
    MongoDatabase db= MongoDBConnection.getDatabase();
    DogDAO dao = new DogDAO();

  // dao.dodaj_cuku(new Dog(null, "Test", 4, "Labrador", "U skloništu", "Veliki"));
    /*
    //Uspjesno dodani pocetni podaci
    dao.ubaciPocetnePodatke();
    ispis(dao);

     */

}


}

