import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class FormularzRejestracji extends JFrame {

    // Deklaracja komponentów
    private JLabel lblTytul;
    private JLabel lblLogin;
    private JTextField txtLogin;
    private JLabel lblHaslo;
    private JPasswordField txtHaslo;
    private JLabel lblPowtorszHaslo;
    private JPasswordField txtPowtorszHaslo;
    private JButton btnZarejestruj;
    private JLabel lblKomunikat;

    // Konstruktor
    public FormularzRejestracji() {
        // Ustawienia okna
        setTitle("Formularz Rejestracji (BoxLayout)");
        setSize(350, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tworzymy panel główny z układem pionowym BoxLayout.Y_AXIS
        JPanel panelGlowny = new JPanel();
        panelGlowny.setLayout(new BoxLayout(panelGlowny, BoxLayout.Y_AXIS));
        // Dodajemy wewnętrzne marginesy dla całego formularza (góra, lewo, dół, prawo)
        panelGlowny.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Rozmiar dla pól tekstowych
        Dimension maxRozmiarPola = new Dimension(Integer.MAX_VALUE, 30);

        // --- 1. Etykieta "Rejestracja" ---
        lblTytul = new JLabel("Rejestracja");
        lblTytul.setFont(new Font("Arial", Font.BOLD, 22));
        lblTytul.setAlignmentX(Component.CENTER_ALIGNMENT); // Środkowanie w BoxLayout
        panelGlowny.add(lblTytul);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 20))); // Odstęp w pionie

        // --- 2. Etykieta i pole "Login:" ---
        lblLogin = new JLabel("Login:");
        lblLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtLogin = new JTextField();
        txtLogin.setMaximumSize(maxRozmiarPola);
        txtLogin.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelGlowny.add(lblLogin);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 5)));
        panelGlowny.add(txtLogin);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 15)));

        // --- 3. Etykieta i pole "Hasło:" ---
        lblHaslo = new JLabel("Hasło:");
        lblHaslo.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtHaslo = new JPasswordField();
        txtHaslo.setMaximumSize(maxRozmiarPola);
        txtHaslo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelGlowny.add(lblHaslo);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 5)));
        panelGlowny.add(txtHaslo);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 15)));

        // --- 4. Etykieta i pole "Powtórz hasło:" ---
        lblPowtorszHaslo = new JLabel("Powtórz hasło:");
        lblPowtorszHaslo.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPowtorszHaslo = new JPasswordField();
        txtPowtorszHaslo.setMaximumSize(maxRozmiarPola);
        txtPowtorszHaslo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelGlowny.add(lblPowtorszHaslo);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 5)));
        panelGlowny.add(txtPowtorszHaslo);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 25)));

        // --- 5. Przycisk "Zarejestruj" ---
        btnZarejestruj = new JButton("Zarejestruj");
        btnZarejestruj.setFont(new Font("Arial", Font.BOLD, 14));
        btnZarejestruj.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelGlowny.add(btnZarejestruj);
        panelGlowny.add(Box.createRigidArea(new Dimension(0, 20)));

        // --- 6. Etykieta komunikatu ---
        lblKomunikat = new JLabel();
        lblKomunikat.setFont(new Font("Arial", Font.PLAIN, 14));
        lblKomunikat.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelGlowny.add(lblKomunikat);

        // --- LOGIKA FORMULARZA (Walidacja haseł) ---
        btnZarejestruj.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Pobieramy hasła jako tablice char[]
                char[] haslo1 = txtHaslo.getPassword();
                char[] haslo2 = txtPowtorszHaslo.getPassword();
                String login = txtLogin.getText().trim();

                // Walidacja na pusty login lub hasło
                if (login.isEmpty() || haslo1.length == 0) {
                    lblKomunikat.setText("Uzupełnij wszystkie pola!");
                    lblKomunikat.setForeground(Color.RED);
                    return;
                }

                // Porównanie obu tablic znaków
                if (Arrays.equals(haslo1, haslo2)) {
                    lblKomunikat.setText("Rejestracja udana!");
                    lblKomunikat.setForeground(new Color(0, 128, 0)); // Ciemnozielony
                } else {
                    lblKomunikat.setText("Hasła nie są zgodne!");
                    lblKomunikat.setForeground(Color.RED);
                }

                // Zerowanie tablic w pamięci ze względów bezpieczeństwa
                Arrays.fill(haslo1, '0');
                Arrays.fill(haslo2, '0');
            }
        });

        // Dodanie panelu i wyświetlenie okna
        add(panelGlowny);
        setVisible(true);
    }

    public static void main(String[] args) {
        // Uruchomienie aplikacji
        new FormularzRejestracji();
    }
}