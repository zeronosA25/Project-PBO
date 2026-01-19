import javax.swing.*;

public class ContohSwing {

    public static void main(String[] args) {

        // 1. Membuat window
        JFrame frame = new JFrame("Contoh Java Swing");

        // 2. Mengatur ukuran window
        frame.setSize(400, 300);

        // 3. Menutup aplikasi saat window ditutup
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 4. Layout manual
        frame.setLayout(null);

        // 5. Label
        JLabel label = new JLabel("Halo, ini Java Swing!");
        label.setBounds(100, 50, 200, 30);
        frame.add(label);

        // 6. Tombol
        JButton button = new JButton("Klik Aku");
        button.setBounds(130, 120, 120, 30);
        frame.add(button);

        // 7. Event ketika tombol diklik
        button.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Tombol berhasil diklik!");
        });

        // 8. Menampilkan window
        frame.setVisible(true);
    }
}
