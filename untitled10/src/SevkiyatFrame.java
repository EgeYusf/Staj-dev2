import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.*;

public class SevkiyatFrame extends JFrame {

    DefaultTableModel model;

    public SevkiyatFrame() {

        setTitle("Sevkiyat Yönetimi");
        setSize(900, 500);
        setLocationRelativeTo(null);

        String[] cols = {
                "Sefer No","Plaka","Plaka2",
                "Çıkış","Varış",
                "Çıkış Saati","Varış Saati",
                "Mesafe","Transit","Durum"
        };

        model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel form = new JPanel(new GridLayout(3, 6, 5, 5));

        JTextField sefer = new JTextField();
        JTextField plaka = new JTextField();
        JTextField plaka2 = new JTextField();
        JTextField cikis = new JTextField();
        JTextField varis = new JTextField();
        JTextField cikisSaat = new JTextField();
        JTextField varisSaat = new JTextField();
        JTextField mesafe = new JTextField();

        JButton ekle = new JButton("EKLE");

        form.add(new JLabel("Sefer"));
        form.add(new JLabel("Plaka"));
        form.add(new JLabel("Plaka2"));
        form.add(new JLabel("Çıkış"));
        form.add(new JLabel("Varış"));
        form.add(new JLabel("Çıkış Saat"));

        form.add(sefer);
        form.add(plaka);
        form.add(plaka2);
        form.add(cikis);
        form.add(varis);
        form.add(cikisSaat);

        form.add(new JLabel("Varış Saat"));
        form.add(new JLabel("Mesafe"));
        form.add(new JLabel(""));
        form.add(varisSaat);
        form.add(mesafe);
        form.add(ekle);

        ekle.addActionListener(e -> {

            String durum = calculateStatus(cikisSaat.getText(), varisSaat.getText());

            model.addRow(new Object[]{
                    sefer.getText(),
                    plaka.getText(),
                    plaka2.getText(),
                    cikis.getText(),
                    varis.getText(),
                    cikisSaat.getText(),
                    varisSaat.getText(),
                    mesafe.getText(),
                    "-",
                    durum
            });
        });

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    // GEÇ / ERKEN HESAPLAMA
    private String calculateStatus(String start, String end) {
        try {
            String[] s = start.split(":");
            String[] e = end.split(":");

            int startMin = Integer.parseInt(s[0]) * 60 + Integer.parseInt(s[1]);
            int endMin = Integer.parseInt(e[0]) * 60 + Integer.parseInt(e[1]);

            int diff = endMin - startMin;

            int hours = diff / 60;

            if (hours > 8) return "⛔ GEÇ";
            else return "✅ ERKEN";

        } catch (Exception ex) {
            return "BİLİNMİYOR";
        }
    }
}