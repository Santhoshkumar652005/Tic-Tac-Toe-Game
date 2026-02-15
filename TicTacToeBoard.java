import javax.swing.*;
import java.awt.*;

public class TicTacToeBoard extends JFrame {

    GameButton[][] buttons = new GameButton[3][3];
    char player = 'X';
    boolean aiMode;
    boolean gameOver = false;

    AIPlayer ai = new AIPlayer();

    public TicTacToeBoard(boolean aiMode) {

        this.aiMode = aiMode;

        setTitle("Tic Tac Toe - Retro Arcade");
        setSize(450, 500);
        setLayout(new BorderLayout());
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel board = new JPanel(new GridLayout(3, 3));
        board.setBackground(Color.BLACK);

        // create buttons
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                buttons[r][c] = new GameButton();
                int row = r, col = c;
                buttons[r][c].addActionListener(e -> handleMove(row, col));
                board.add(buttons[r][c]);
            }
        }

        JButton restart = RetroTheme.createMenuButton("RESTART");
        restart.addActionListener(e -> restartGame());

        add(board, BorderLayout.CENTER);
        add(restart, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    void handleMove(int row, int col) {

        if (gameOver || !buttons[row][col].getText().equals("")) return;

        buttons[row][col].setText(String.valueOf(player));
        SoundPlayer.playClick();

        if (haveWon(player)) {
            announceWinner(player);
            return;
        }

        if (isDraw()) {
            JOptionPane.showMessageDialog(this, "Game Draw!");
            gameOver = true;
            return;
        }

        // AI Move
        if (aiMode && player == 'X') {
            player = 'O';
            int[] bestMove = ai.findBestMove(buttons);
            buttons[bestMove[0]][bestMove[1]].setText("O");
            SoundPlayer.playClick();

            if (haveWon('O')) {
                announceWinner('O');
                return;
            }

            player = 'X';
        } else {
            player = (player == 'X') ? 'O' : 'X';
        }
    }

    void announceWinner(char player) {
        SoundPlayer.playWin();
        JOptionPane.showMessageDialog(this, "Player " + player + " Wins!");
        gameOver = true;
    }

    boolean haveWon(char p) {
        for (int i = 0; i < 3; i++) {
            if (check(buttons[i][0], buttons[i][1], buttons[i][2], p)) return true;
            if (check(buttons[0][i], buttons[1][i], buttons[2][i], p)) return true;
        }
        return check(buttons[0][0], buttons[1][1], buttons[2][2], p) ||
               check(buttons[0][2], buttons[1][1], buttons[2][0], p);
    }

    boolean check(JButton a, JButton b, JButton c, char p) {
        return a.getText().equals("" + p) &&
               b.getText().equals("" + p) &&
               c.getText().equals("" + p);
    }

    boolean isDraw() {
        for (GameButton[] row : buttons)
            for (GameButton b : row)
                if (b.getText().equals("")) return false;
        return true;
    }

    void restartGame() {
        dispose();
        new GameModeScreen();
    }
}

