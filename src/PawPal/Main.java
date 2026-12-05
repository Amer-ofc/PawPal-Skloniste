package PawPal;

import com.formdev.flatlaf.FlatLightLaf;
import com.mongodb.client.MongoDatabase;

import javax.swing.*;
public class Main {
    //Napravili smo metodu od standardnog ispisa radi lakseg pregleda i testiranja
   /*static void ispis(DogDAO dao){
        for (Dog d : dao.ispisi_svih_cuka()) {
            System.out.println(d.getId() + " | " + d.getIme() + " | " + d.getDob()
                    + " | " + d.getPasmina() + " | " + d.getStatus() + " | " + d.getVelicina());
        }*/

    public static void main(String[] args) {
        FlatLightLaf.setup();
        MongoDatabase db = MongoDBConnection.getDatabase();
        DogDAO dao = new DogDAO();
        new DogDAO().ubaciPocetnePodatke();

        JFrame frame = new JFrame("PawPal Kartoteka");
        frame.setContentPane(new PawPal().getGlavniPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);


        // dao.dodaj_cuku(new Dog(null, "Test", 4, "Labrador", "U skloništu", "Veliki"));
    /*
    //Uspjesno dodani pocetni podaci
    dao.ubaciPocetnePodatke();
    ispis(dao);

     */
        //Testiranje update-a - uspjesno
    /*
    Dog d = dao.ispisi_svih_cuka().get(0);
    d.setIme("Novo");
    dao.azuriraj_cuku(d);
    ispis(dao);

    String id = dao.ispisi_svih_cuka().get(1).getId();
    dao.udomi_cuku(id);
    ispis(dao);

    System.out.println("Udomljenih: " + dao.UkupanBroj_pasa("Udomljen"));
    System.out.println("Velikih: " + dao.UkupanBroj_pasa_po_velicini("Veliki"));
*/


        //izgled
    }
}





