package PawPal;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCursor;
import java.util.ArrayList;

import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.types.ObjectId;

public class DogDAO{

    private final MongoCollection<Document> kolekcija;
    public  DogDAO()
    {
        MongoDatabase db=MongoDBConnection.getDatabase();
        kolekcija=db.getCollection("dogs");
    }

    //Snimanje cuke u bazu
    public void dodaj_cuku(Dog d){kolekcija.insertOne(d.toDocument());}

// ispis svih cuka koji su snimljeni u bazi
public ArrayList<Dog> ispisi_svih_cuka() {
    ArrayList<Dog> list = new ArrayList<>();
    MongoCursor<Document> cursor = kolekcija.find().iterator();
    while (cursor.hasNext()) {
        Document d = cursor.next();
        list.add(new Dog(
                d.getObjectId("_id").toString(),
                d.getString("ime"),
                d.getInteger("dob"),
                d.getString("pasmina"),
                d.getString("status"),
                d.getString("velicina")

        ));
    }
    return list;
}
    public int UkupanBroj_pasa(String status) {
        int broj = 0;
        for (Dog d : ispisi_svih_cuka()) {
            if (d.getStatus().equals(status)) {
                broj++;
            }
        }
        return broj;
    }
    public int UkupanBroj_pasa_po_velicini(String velicina) {
        int broj = 0;
        for (Dog d : ispisi_svih_cuka()) {
            if (d.getVelicina().equals(velicina)) {
                broj++;
            }
        }
        return broj;
    }
//Azuriranje
    public void azuriraj_cuku(Dog d) {
        kolekcija.updateOne(
                Filters.eq("_id", new ObjectId(d.getId())),
                Updates.combine(
                        Updates.set("ime", d.getIme()),
                        Updates.set("dob", d.getDob()),
                        Updates.set("pasmina", d.getPasmina()),
                        Updates.set("status", d.getStatus()),
                        Updates.set("velicina", d.getVelicina())
                )
        );
    }

    //Brisanje cuke
    public void obrisi_cuku(String id){
        kolekcija.deleteOne(Filters.eq("_id", new ObjectId(id)));
    }

    //Udomljavanje
    public void udomi_cuku(String id){
        kolekcija.updateOne(
                Filters.eq("_id", new ObjectId(id)),

                        Updates.set("status","Udomljen")
                );
    }

    //Pocetni podaci
    public void ubaciPocetnePodatke(){
        if(kolekcija.countDocuments()==0){
            dodaj_cuku(new Dog(null,"Rex",3,"Mješanac","U skolništu","Srednji"));
            dodaj_cuku(new Dog(null,"Luna",1,"Labrador","U skolništu","Mali"));
            dodaj_cuku(new Dog(null,"Boris",7,"Mješanac","U skolništu","Veliki"));
            dodaj_cuku(new Dog(null,"Zara",1,"Husky","U skolništu","Srednji"));

        }

    }

        }