import javax.swing.*;
import java.awt.*;

public class RetroTheme {

    public static JButton createMenuButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Press Start 2P", Font.BOLD, 14));
        btn.setBackground(Color.BLACK);
        btn.setForeground(Color.BLUE);
        btn.setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));

        btn.setFocusPainted(false);
        btn.setOpaque(true);

        return btn;
    }
}
