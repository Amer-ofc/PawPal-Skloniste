package PawPal;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ActivityLog {

    public static void zapisi (String opis){
      //Formater datuma i kreiranje vrijeme sa formatom koji smo zadali
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String vrijeme = LocalDateTime.now().format(format);
        //Ponovo koristimo file writer za upisivanje u dnevnik u slucaju da
        //nesto ne radi, postavljen je try catch blok sa exceptionom
        try(FileWriter pisac = new FileWriter("dnevnik.log",true)) {
            pisac.write("["+ vrijeme  + "]" + opis + "\n");

        }catch(IOException e){
            System.out.println("Greška u pisanju u dnevnik!!");
        }
    }

}
