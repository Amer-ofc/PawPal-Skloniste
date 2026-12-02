import java.util.Scanner;

public class Dog {
    private static int brojac=0;
    private int id;
    private String ime;
    private int dob;
    private String pasmina;

    public Dog() {
        brojac++;
        id= brojac;
    }

    public Dog(String ime, int dob, String pasmina) {
        this.ime = ime;
        this.dob = dob;
        this.pasmina = pasmina;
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
    public int getID(){
        return id;
    }
    public void setPasmina(String pasmina) {
        this.pasmina = pasmina;
    }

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
}
