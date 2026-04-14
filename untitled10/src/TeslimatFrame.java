import javax.swing.*;
import java.awt.*;

public class TeslimatFrame extends JFrame {

    public TeslimatFrame() {

        setTitle("Teslimat Durumu");
        setSize(500, 300);
        setLocationRelativeTo(null);

        JButton btn = new JButton("Durum Seç");

        btn.addActionListener(e -> {

            String[] options = {
                    "✔ Teslim Edildi",
                    "🚚 Sevkiyatta",
                    "❌ İade"
            };

            String result = (String) JOptionPane.showInputDialog(
                    this,
                    "Durum Seç",
                    "Teslimat",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            JOptionPane.showMessageDialog(this, "Seçilen: " + result);
        });

        add(btn);
        setVisible(true);
    }
}