package PawPal;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCursor;
import java.util.ArrayList;
import org.bson.Document;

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
            if (d.getStatus().equals("status")) {
                broj++;
            }
        }
        return broj;
    }
    public int UkupanBroj_pasa_po_velicini(String velicina) {
        int broj = 0;
        for (Dog d : ispisi_svih_cuka()) {
            if (d.getStatus().equals("velicina")) {
                broj++;
            }
        }
        return broj;
    }

        }