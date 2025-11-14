import javax.swing.*;
import java.net.URL;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator ErminHam");
        frame.setContentPane(new CalulatorHam().getMainPanel());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
//        frame.setSize(670, 750);
        frame.setVisible(true);



        try {
            // 🔹 Učitaj sliku iz istog paketa gdje je i Main.class
            URL imgURL = Main.class.getResource("/Logo/logo.jpg");
            if (imgURL != null) {
                ImageIcon icon = new ImageIcon(imgURL);
                frame.setIconImage(icon.getImage());
            } else {
                JOptionPane.showMessageDialog(frame, "⚠️ Ikonica nije pronađena (logo.jpg).");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "❌ Greška pri učitavanju ikonice: " + e.getMessage());
        }
    }
}
