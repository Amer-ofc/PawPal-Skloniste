package PawPal;

import org.bson.Document;

import java.util.Scanner;

public class Dog {
    private String id;
    private String ime;
    private int dob;
    private String pasmina;
    private String status;
    private String velicina;



    public Dog(String id,String ime, int dob, String pasmina ,String status, String velicina) {
        this.id=id;
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
        this.status= status;
        this.velicina=velicina;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public int getDob() {
        return dob;
    }

    public void setDob(int dob) {
        this.dob = dob;
    }

    public String getPasmina() {
        return pasmina;
    }

    public String getId(){
        return id;
    }
    public void setPasmina(String pasmina) {
        this.pasmina = pasmina;
    }


    // Dodavanje settera i gettera za ID,status,velicina koje su dodane u ovu klasu
    public void setId(String id){this.id=id;}

    public String getStatus(){return status;}
    public void setStatus(String status){this.status=status;}

    public String getVelicina(){return velicina;}
    public void setVelicina(String velicina){this.velicina=velicina;}

    public void unosCuka(Scanner input) {
        System.out.print("Unesite ime cuke: ");
        this.ime = input.nextLine();
        System.out.print("Unesite dob cuke: ");
        this.dob = input.nextInt();

        input.nextLine();

        System.out.println("Unesite pasminu: ");
        System.out.println("1 - Labrador");
        System.out.println("2 - Njemački ovčar");
        System.out.println("3 - Pudla");
        System.out.println("4 - Haski");
        System.out.println("5 - Mjesanac");
        System.out.println("Vas izbor:");
        int izborPasmine=input.nextInt();
        input.nextLine();
        switch (izborPasmine) {
            case 1:
                this.pasmina = "Labrador";
                break;
            case 2:
                this.pasmina="Njemacki ovcar";
                break;
            case 3:
                this.pasmina="Pudla";
                break;
            case 4:
                this.pasmina="Haski";
                break;
            case 5:
                this.pasmina="Mjesanac";
                break;
            default:
                System.out.println("Neispravan broj pasa.");
                break;
        }

    }
// Dodavanje metode toDocument u kojoj se Java objekat pretvara u Mongo dokument za zapisivanje u bazu
    public Document toDocument() {
        return new Document("ime",ime)
                .append("dob",dob)
                .append("pasmina",pasmina)
                .append("status",status)
                .append("velicina",velicina);
    }
}
