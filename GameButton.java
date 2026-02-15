import javax.swing.*;
import java.awt.*;

public class GameButton extends JButton {

    public GameButton() {
        super("");
        setFont(new Font("Press Start 2P", Font.BOLD, 40));
        setForeground(Color.GREEN);
        setBackground(Color.BLACK);
        setFocusPainted(false);
        setBorder(BorderFactory.createLineBorder(Color.GREEN, 3));
    }
}
