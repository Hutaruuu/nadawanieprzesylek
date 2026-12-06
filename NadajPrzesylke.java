import javax.swing.*;
import java.awt.*;

public class NadajPrzesylke extends JFrame {

    JRadioButton pocztowka = new JRadioButton("Pocztówka", true);
    JRadioButton list = new JRadioButton("List");
    JRadioButton paczka = new JRadioButton("Paczka");

    JTextField ulica = new JTextField(20);
    JTextField kod = new JTextField(10);
    JTextField miasto = new JTextField(20);

    JLabel obraz = new JLabel();
    JLabel cena = new JLabel("Cena: ");

    public NadajPrzesylke() {
        setTitle("Nadaj Przesyłkę - Gracjan Jakubowski kl5tp");
        setSize(620, 330);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

       
        JPanel rodzaj = new JPanel();
        rodzaj.setBorder(BorderFactory.createTitledBorder("Rodzaj przesyłki"));
        rodzaj.setLayout(new GridLayout(3, 1));

        ButtonGroup grupa = new ButtonGroup();
        grupa.add(pocztowka);
        grupa.add(list);
        grupa.add(paczka);

        rodzaj.add(pocztowka);
        rodzaj.add(list);
        rodzaj.add(paczka);

      
        JPanel adres = new JPanel(new GridLayout(6, 1, 5, 2));
        adres.setBorder(BorderFactory.createTitledBorder("Dane adresowe"));
        adres.add(new JLabel("Ulica z numerem"));
        adres.add(ulica);
        adres.add(new JLabel("Kod pocztowy"));
        adres.add(kod);
        adres.add(new JLabel("Miasto"));
        adres.add(miasto);

      
        JButton sprawdz = new JButton("Sprawdź Cenę");
        sprawdz.addActionListener(e -> sprawdzCene());

       
        obraz.setIcon(new ImageIcon("pocztowka.png"));
        cena.setFont(new Font("Arial", Font.BOLD, 18));

        JPanel lewa = new JPanel(new BorderLayout(5, 5));
        lewa.add(rodzaj, BorderLayout.NORTH);
        lewa.add(sprawdz, BorderLayout.CENTER);

        JPanel dolLewy = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        dolLewy.add(obraz);
        dolLewy.add(cena);
        lewa.add(dolLewy, BorderLayout.SOUTH);

        JPanel srodek = new JPanel(new GridLayout(1, 2, 20, 0));
        srodek.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        srodek.add(lewa);
        srodek.add(adres);

        JButton zatwierdz = new JButton("Zatwierdź");
        zatwierdz.addActionListener(e -> zatwierdzDane());

        add(srodek, BorderLayout.CENTER);
        add(zatwierdz, BorderLayout.SOUTH);
    }

    void sprawdzCene() {
        if (pocztowka.isSelected()) {
            obraz.setIcon(new ImageIcon("pocztowka.png"));
            cena.setText("Cena: 1 zł");
        } else if (list.isSelected()) {
            obraz.setIcon(new ImageIcon("list.png"));
            cena.setText("Cena: 1,5 zł");
        } else if (paczka.isSelected()) {
            obraz.setIcon(new ImageIcon("paczka.png"));
            cena.setText("Cena: 10 zł");
        }
    }

    void zatwierdzDane() {
        String kodPocztowy = kod.getText();

        if (kodPocztowy.length() != 5) {
            JOptionPane.showMessageDialog(this,
                    "Nieprawidłowa liczba cyfr w kodzie pocztowym");
        } else if (!kodPocztowy.matches("[0-9]{5}")) {
            JOptionPane.showMessageDialog(this,
                    "Kod pocztowy powinien się składać z samych cyfr");
        } else {
            JOptionPane.showMessageDialog(this,
                    "Dane przesyłki zostały wprowadzone");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            NadajPrzesylke okno = new NadajPrzesylke();
            okno.setVisible(true);
        });
    }
}
