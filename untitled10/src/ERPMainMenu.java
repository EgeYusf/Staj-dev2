import javax.swing.*;
import java.awt.*;

public class ERPMainMenu extends JFrame {

    public ERPMainMenu() {

        setTitle("EKOL ERP - Ana Panel");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(3, 1, 10, 10));

        JButton sevkiyatBtn = new JButton("🚚 Sevkiyat");
        JButton teslimatBtn = new JButton("📦 Teslimat");
        JButton faturaBtn = new JButton("📄 Fatura");

        add(sevkiyatBtn);
        add(teslimatBtn);
        add(faturaBtn);

        sevkiyatBtn.addActionListener(e -> new SevkiyatFrame());
        teslimatBtn.addActionListener(e -> new TeslimatFrame());
        faturaBtn.addActionListener(e -> new FaturaFrame());

        setVisible(true);
    }
}