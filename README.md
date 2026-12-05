PawPal Kartoteka

Aplikacija za evidenciju pasa u skloništu PawPal. Podaci se čuvaju u MongoDB bazi,pa ostaju zapisani
i nakon zatvaranja aplikacije. Projekat je rađen za predmet Programiranje u Javi (Projekat 1).

Autor: Amer Bošnjaković

Korištene tehnologije:
Java verzija 25
Swing - IntelliJ GUI Designer
MongoDB (lokalno, mognodb://localhost:27017)
FlatLaf (moderan izgled sučelja)

Setup:
1. Instalirati i pokrenuti MongoDB na localhost:27017. Opcionalno instalirali MongoDB Compass za olakšan pregled baze.
2. U IntelliJ IDEA - provjeriti da su dodane biblioteke:
-mongodb-driver-sync (bson i mongodb-driver-core)
-flatlaf
3. Pokrenuti klasu Main

Prvi prvom pokretanju baza se automatski popuni sa četiri psa. Ako kolekcija već sadrži podatke,
početni podaci se neće dodati ponovo.

Struktura projekta
Klasa Main - Pokreće aplikaciju, postavlja izgled (FlatLaf), ubacuje početne podatke i otvara prozor.
PawPal - Grafičko sučelje: tabela, polja za unos, padajući popisi i dugmad sa njihovom logikom
Klasa Dog - Model psa (id,ime,dob,pasmina,status,veličina) i metoda toDocument() koja pretvara objekte u MongoDB dokument.
Klasa DogDAO - Sav rad sa bazom je unutar nje: upis, čitanje, ažuriranje, brisanje, udomljavanje, brojanje i početni podaci.
Klasa MongoDBConnection - služi za upostavljanje veze sa MongoDB bazom.
Klasa AcitvityLog - Dnevnik aktivnosti zapisuje akcije nad bazom u dnevnik.log

Aplikacija je podjeljena u slojeve : GUI ne komunicira direktno sa bazom, već preko klase DogDao.
Svaki pas je jedan dokument u kolekciji dogs.

Funkcije
Prikaz: tabela prikazuje sve pse iz baze (ime, dob, pasmina, status, veličina). ID se ne prikazuje, nego se čuva u listi koja prati redove tabele.
Upiši psa: unos imena, dobi, pasmine, statusa i veličine uz provjeru (ime ne smije biti prazno, dob mora biti cijeli broj). Nakon upisa tabela se osvježava.
Ažuriraj: odabirom reda u tabeli podaci se učitaju u polja. Nakon izmjene klik na "Ažuriraj" mijenja zapis u bazi preko njegovog _id.
Briši: nakon odabira reda prikazuje se potvrda "Jeste li sigurni da želite izbrisati ovaj karton?". Brisanje služi za pogrešno upisanog psa.
Udomi psa: nakon potvrde status psa se mijenja u "Udomljen". Zapis ostaje u bazi, jer udomljavanje nije brisanje i povijest psa mora ostati zabilježena.
Padajući popisi: Status (U skloništu, Udomljen, Na liječenju), Veličina (Mali, Srednji, Veliki) i Pasmina.
Export: zapisuje izvještaj u TXT datoteku po izboru korisnika (ukupan broj pasa, broj po statusu i broj po veličini).
Dnevnik aktivnosti (bonus): svaki upis, ažuriranje, brisanje i udomljavanje zapisuje se u dnevnik.log s vremenskom oznakom i opisom.

Način korištenja:
1. Pokrenuti aplikaciju iz Main.java. Pojavljuje se prozor u kojem je tabela i 5 dugmadi.
2. Novi pas : Polja se trebaju popuniti i kliknuti "Upiši psa"
3.Izmjena : Kliknuti na red koji želite izmjeniti, promjeniti podatke i kliknuti na "Ažuriraj"
4. Udomljavanje : odabrati psa klikom na red, i klik na "Udomi psa" i potvrditi u pop-upu koji iskoči
5. Brisanje : odabrati red i klik "Briši" , potvrditi na pop-upu.
6.Izvještaj : klik na "Export" i odabrati gdje će se file spremiti.


Primjer izvještaja (Izvjestaj.txt):
Ukupno pasa: 4
U skloništu: 4
Udomljeni: 0
Na liječenju: 0

Po veličini:
Mali: 0
Srednji: 2
Veliki: 2

Primjer dnevnika (dnevnik.log):
[05/12/2026 11:21:51]UPIS: dodan pas Tina,pasmina:Labrador
[05/12/2026 11:21:59]AŽURIRANJE: pas Tina,ID:6b13e5bf1d356a5b670524ca
[05/12/2026 11:22:07]BRISANJE: pas Tina,ID:6b13e5bf1d356a5b670524ca
[05/12/2026 11:22:25]UPIS: dodan pas Zara,pasmina:Husky

