public class AIPlayer {

    public int[] findBestMove(GameButton[][] board) {

        int bestScore = Integer.MIN_VALUE;
        int[] move = {-1, -1};

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {

                if (board[r][c].getText().equals("")) {

                    board[r][c].setText("O");
                    int score = minimax(board, false);
                    board[r][c].setText("");

                    if (score > bestScore) {
                        bestScore = score;
                        move[0] = r;
                        move[1] = c;
                    }
                }
            }
        }

        return move;
    }

    int minimax(GameButton[][] board, boolean isMax) {

        String winner = evaluateWinner(board);
        if (winner.equals("O")) return 1;
        if (winner.equals("X")) return -1;
        if (isFull(board)) return 0;

        int bestScore = isMax ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {

                if (board[r][c].getText().equals("")) {

                    board[r][c].setText(isMax ? "O" : "X");
                    int score = minimax(board, !isMax);
                    board[r][c].setText("");

                    if (isMax)
                        bestScore = Math.max(score, bestScore);
                    else
                        bestScore = Math.min(score, bestScore);
                }
            }
        }

        return bestScore;
    }

    boolean isFull(GameButton[][] buttons) {
        for (GameButton[] row : buttons)
            for (GameButton b : row)
                if (b.getText().equals("")) return false;
        return true;
    }

    String evaluateWinner(GameButton[][] b) {

        for (int i = 0; i < 3; i++) {
            if (b[i][0].getText().equals(b[i][1].getText()) &&
                b[i][1].getText().equals(b[i][2].getText()) &&
                !b[i][0].getText().equals(""))
                return b[i][0].getText();
        }

        for (int i = 0; i < 3; i++) {
            if (b[0][i].getText().equals(b[1][i].getText()) &&
                b[1][i].getText().equals(b[2][i].getText()) &&
                !b[0][i].getText().equals(""))
                return b[0][i].getText();
        }

        if (b[0][0].getText().equals(b[1][1].getText()) &&
            b[1][1].getText().equals(b[2][2].getText()) &&
            !b[0][0].getText().equals(""))
            return b[0][0].getText();

        if (b[0][2].getText().equals(b[1][1].getText()) &&
            b[1][1].getText().equals(b[2][0].getText()) &&
            !b[0][2].getText().equals(""))
            return b[0][2].getText();

        return "";
    }
}

