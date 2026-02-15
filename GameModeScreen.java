import javax.swing.*;
import java.awt.*;

public class GameModeScreen extends JFrame {

    public GameModeScreen() {

        setTitle("Tic Tac Toe - Retro Mode");
        setSize(400, 400);
        setResizable(false);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("TIC TAC TOE", SwingConstants.CENTER);
        title.setFont(new Font("Press Start 2P", Font.BOLD, 22));
        title.setBounds(50, 40, 300, 50);
        add(title);

        JButton aiButton = RetroTheme.createMenuButton("PLAY VS AI");
        aiButton.setBounds(80, 130, 240, 50);
        aiButton.addActionListener(e -> {
            dispose();
            new TicTacToeBoard(true);
        });
        add(aiButton);

        JButton twoPlayerButton = RetroTheme.createMenuButton("TWO PLAYER");
        twoPlayerButton.setBounds(80, 200, 240, 50);
        twoPlayerButton.addActionListener(e -> {
            dispose();
            new TicTacToeBoard(false);
        });
        add(twoPlayerButton);

        setLocationRelativeTo(null);
        setVisible(true);
    }
}
