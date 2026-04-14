import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FaturaFrame extends JFrame {

    public FaturaFrame() {

        setTitle("Fatura & Sevkiyat Detay");
        setSize(800, 400);
        setLocationRelativeTo(null);

        String[] cols = {
                "Sefer No",
                "Plaka",
                "Hacim",
                "Kg",
                "Koli",
                "Palet",
                "Teslimat Noktası",
                "Alıcı"
        };

        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JPanel form = new JPanel(new GridLayout(2, 8, 5, 5));

        JTextField sefer = new JTextField();
        JTextField plaka = new JTextField();
        JTextField hacim = new JTextField();
        JTextField kg = new JTextField();
        JTextField koli = new JTextField();
        JTextField palet = new JTextField();
        JTextField nokta = new JTextField();
        JTextField alici = new JTextField();

        JButton ekle = new JButton("EKLE");

        form.add(new JLabel("Sefer"));
        form.add(new JLabel("Plaka"));
        form.add(new JLabel("Hacim"));
        form.add(new JLabel("Kg"));
        form.add(new JLabel("Koli"));
        form.add(new JLabel("Palet"));
        form.add(new JLabel("Nokta"));
        form.add(new JLabel("Alıcı"));

        form.add(sefer);
        form.add(plaka);
        form.add(hacim);
        form.add(kg);
        form.add(koli);
        form.add(palet);
        form.add(nokta);
        form.add(alici);

        ekle.addActionListener(e -> {
            model.addRow(new Object[]{
                    sefer.getText(),
                    plaka.getText(),
                    hacim.getText(),
                    kg.getText(),
                    koli.getText(),
                    palet.getText(),
                    nokta.getText(),
                    alici.getText()
            });
        });

        add(form, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }
}