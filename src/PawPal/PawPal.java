package PawPal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
                    dob = Integer.parseInt(imeField.getText());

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

            }
        });
        osvjeziTabelu();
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
                int odgovor=JOptionPane.showConfirmDialog(glavniPanel,"Jeste li sigurni da zelite izbrisati ovog psa","Potvrda brisanja",JOptionPane.YES_NO_OPTION);

                if(odgovor == JOptionPane.YES_OPTION){
                    String id = cuke.get(red).getId();
                    dao.obrisi_cuku(id);
                    osvjeziTabelu();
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

