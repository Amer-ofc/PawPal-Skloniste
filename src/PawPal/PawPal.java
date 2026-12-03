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
    private ArrayList<Dog> psi = new ArrayList<>();
    private DefaultTableModel dtm;

    public PawPal() {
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
                String ime=imeField.getText();
                if(ime.isEmpty()){
                    JOptionPane.showMessageDialog(glavniPanel,"Molimo unesite ime psa!");
                    return;
                }
                int dob;
                try{
                    dob=Integer.parseInt(imeField.getText());

                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(glavniPanel,"Dob mora biti cijeli broj!");
                    return;
                }
                Dog cuko = new Dog (null,ime,dob,(String) pasminaCombo.getSelectedItem(),(String) statusCombo.getSelectedItem(),(String) velicinaCombo.getSelectedItem());
                dao.dodaj_cuku(cuko);
            }
        });
    }
}
