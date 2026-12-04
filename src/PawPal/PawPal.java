package PawPal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class PawPal {
    private JPanel glavniPanel;
    private JButton brisiButton;
    private JButton upisiButton;
    private JTable tabela;
    private JTextField imeField;
    private JTextField dobField;
    private JComboBox pasminaCombo;
    private JComboBox statusCombo;
    private JComboBox velicinaCombo;
    private JButton azurirajButton;
    private JButton udomiButton;
    private JButton exportButton;

    private DogDAO dao = new DogDAO();
    private ArrayList<Dog> cuke = new ArrayList<>();
    private DefaultTableModel model;

    public PawPal() {
//Ovdje smo modelu dodjeli nazive kolona kao i broj redova, i takoder smo ukinuli da klikom na tabelu
// mogu se izmjeniti podaci koji ne mjenjaju direktno nista u bazi
        model = new DefaultTableModel(
                new String[]{"Ime", "Dob", "Pasmina", "Status", "Veličina"}, 0) {
            @Override
            public boolean isCellEditable(int red, int kolona) {
                return false;
            }
        };
        tabela.setModel(model);

        //Dodavanje item-a u combo boxove
        pasminaCombo.addItem("Labrador");
        pasminaCombo.addItem("Njemacki ovcar");
        pasminaCombo.addItem("Pudla");
        pasminaCombo.addItem("Husky");
        pasminaCombo.addItem("Mjesanac");

        statusCombo.addItem("U skloništu");
        statusCombo.addItem("Udomljen");
        statusCombo.addItem("Na liječenju");

        velicinaCombo.addItem("Mali");
        velicinaCombo.addItem("Srednji");
        velicinaCombo.addItem("Veliki");

//Klikom na dugme upisi psa se izvrsava kod,gdje se provjerava
// unos prva dva text fielda i selektovani item 3 combo boxa
        upisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String ime = imeField.getText();
                if (ime.isEmpty()) {
                    JOptionPane.showMessageDialog(glavniPanel, "Molimo unesite ime psa!");
                    return;
                }
                int dob;
                try {
                    dob = Integer.parseInt(dobField.getText());

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(glavniPanel, "Dob mora biti cijeli broj!");
                    return;
                }
                Dog cuko = new Dog(null, ime, dob, (String) pasminaCombo.getSelectedItem(), (String) statusCombo.getSelectedItem(), (String) velicinaCombo.getSelectedItem());
                dao.dodaj_cuku(cuko);
                osvjeziTabelu();
            }

        });
        azurirajButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            int red = tabela.getSelectedRow();
            if (red == -1) {
                JOptionPane.showMessageDialog(glavniPanel, "Molimo izaberite red!");
                return;

            }
                String ime = imeField.getText();
                if (ime.isEmpty()) {
                    JOptionPane.showMessageDialog(glavniPanel, "Molimo unesite ime psa!");
                    return;
                }
                int dob;
                try {
                    dob = Integer.parseInt(dobField.getText());

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(glavniPanel, "Dob mora biti cijeli broj!");
                    return;
                }
                Dog cuko = new Dog(cuke.get(red).getId(), ime, dob, (String) pasminaCombo.getSelectedItem(), (String) statusCombo.getSelectedItem(), (String) velicinaCombo.getSelectedItem());
                dao.azuriraj_cuku(cuko);
                osvjeziTabelu();



            }
        });
        osvjeziTabelu();

        //Ovaj dio koda omogucava da se prilikom klika na odredeni red u tabeli
        //Popuni dva txtfielda ispod i tri combovoxa za lakse azuriranje
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int red = tabela.getSelectedRow();
            if (red == -1) return;
            Dog pas = cuke.get(red);
            imeField.setText(pas.getIme());
            dobField.setText(String.valueOf(pas.getDob()));
            pasminaCombo.setSelectedItem(pas.getPasmina());
            statusCombo.setSelectedItem(pas.getStatus());
            velicinaCombo.setSelectedItem(pas.getVelicina());
        });
//U brisi button akciju provjeravamo da li je odabran redm izbacujemo pop up da li sigurno zelite izbrisati psa
        //i nakon toga provjeravamo ako je da brisemo i refresh tabele radimo
        brisiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = tabela.getSelectedRow();
                if (red == -1 ){
                    JOptionPane.showMessageDialog(glavniPanel, "Molimo izaberite red");
                    return;

                }
                int odgovor=JOptionPane.showConfirmDialog(glavniPanel,"Jeste li sigurni da zelite izbrisati ovaj karton?","Potvrda brisanja",JOptionPane.YES_NO_OPTION);

                if(odgovor == JOptionPane.YES_OPTION){
                    String id = cuke.get(red).getId();
                    dao.obrisi_cuku(id);
                    osvjeziTabelu();
                }
            }
        });
        udomiButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = tabela.getSelectedRow();
                if (red == -1 ){
                    JOptionPane.showMessageDialog(glavniPanel, "Molimo izaberite red");
                    return;

                }
                int odgovor=JOptionPane.showConfirmDialog(glavniPanel,"Udomi psa?","Potvrda udomljvanja",JOptionPane.YES_NO_OPTION);

                if(odgovor == JOptionPane.YES_OPTION){
                    String id = cuke.get(red).getId();
                    dao.udomi_cuku(id);
                    osvjeziTabelu();
                }
            }
        });
        exportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser izbor = new JFileChooser();
                izbor.setSelectedFile(new File("Izvjestaj.txt"));
                if (izbor.showSaveDialog(glavniPanel) != JFileChooser.APPROVE_OPTION) {
                    return;
                }
                File fajl = izbor.getSelectedFile();
                try (FileWriter pisac = new FileWriter(fajl)) {
                    pisac.write("Ukupno pasa: " + cuke.size() + "\n");
                    pisac.write("U skloništu: " + dao.UkupanBroj_pasa("U skloništu") + "\n");
                    pisac.write("Udomljeni: " + dao.UkupanBroj_pasa("Udomljen") + "\n");
                    pisac.write("Na liječenju: " + dao.UkupanBroj_pasa("Na liječenju") + "\n");
                    pisac.write("\n");
                    pisac.write("Po veličini:\n");
                    pisac.write("Mali: " + dao.UkupanBroj_pasa_po_velicini("Mali") + "\n");
                    pisac.write("Srednji: " + dao.UkupanBroj_pasa_po_velicini("Srednji") + "\n");
                    pisac.write("Veliki: " + dao.UkupanBroj_pasa_po_velicini("Veliki") + "\n");

                    JOptionPane.showMessageDialog(glavniPanel, "Izvještaj je uspješno spremljen.");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(glavniPanel, "Greška pri spremanju fajla!");
                }
            }
        });
    }


    //Takoder i ovdje koristimo model kako bih refresh tabele uradili

    private void osvjeziTabelu() {
        model.setRowCount(0);
        cuke = dao.ispisi_svih_cuka();
        for (Dog d : cuke) {
            model.addRow(new Object[]{d.getIme(), d.getDob(),
                    d.getPasmina(), d.getStatus(), d.getVelicina()});
        }
    }
    public JPanel getGlavniPanel() {
        return glavniPanel;
    }
}

