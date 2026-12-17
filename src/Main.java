import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame pencere = new JFrame("Schedule For Myself");
        pencere.setSize(1300, 1000);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pencerenin genel yerleşimini BorderLayout yapıyoruz
        pencere.setLayout(new BorderLayout());

        // 1. ÜST KISIM (NORTH): Butonlar paneli
        JPanel ustPanel = new JPanel();
        ustPanel.setBackground(Color.LIGHT_GRAY);
        JButton btnYeniGorev = new JButton("Yeni Görev Ekle");
        ustPanel.add(btnYeniGorev);
        pencere.add(ustPanel, BorderLayout.NORTH);

        // 2. SOL KISIM (WEST): Saatler paneli
        JPanel saatPanel = new JPanel();
        saatPanel.setPreferredSize(new Dimension(80, 0)); // Genişliği 80 piksel
        saatPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        JLabel saatlerLabel = new JLabel("Saatler (00-24)");
        saatPanel.add(saatlerLabel);
        pencere.add(saatPanel, BorderLayout.WEST);

        // 3. ORTA KISIM (CENTER): Haftanın 7 günü paneli
        JPanel haftaPaneli = new JPanel(new GridLayout(1, 7));
        String[] gunler = {"Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar"};

        for (String gun : gunler) {
            JPanel gunPaneli = new JPanel();
            gunPaneli.setBorder(BorderFactory.createLineBorder(Color.GRAY)); // Çizgileri görelim

            JLabel baslik = new JLabel(gun);
            gunPaneli.add(baslik);

            haftaPaneli.add(gunPaneli);
        }

        // Hafta panelini ortaya ekliyoruz
        pencere.add(haftaPaneli, BorderLayout.CENTER);

        pencere.setVisible(true);
    }
}