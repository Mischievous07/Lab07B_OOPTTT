import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeFrame extends JFrame {
    private static final int SIZE = 3;
    private final TTTGame game;
    private final TTTTileButton[][] buttons;

    public TicTacToeFrame() {
        super("Tic Tac Toe - Again");
        game = new TTTGame();
        buttons = new TTTTileButton[SIZE][SIZE];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(SIZE, SIZE, 3, 3));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        ButtonHandler handler = new ButtonHandler();

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                TTTTileButton btn = new TTTTileButton(r, c);
                btn.addActionListener(handler);
                buttons[r][c] = btn;
                boardPanel.add(btn);
            }
        }

        JButton quitBtn = new JButton("Quit");
        quitBtn.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    TicTacToeFrame.this,
                    "Are you sure you want to quit?",
                    "Quit",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        add(boardPanel, BorderLayout.CENTER);
        add(quitBtn, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void updateUIFromModel() {
        TTTBoard board = game.getBoard();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                char mark = board.getMark(r, c);
                buttons[r][c].setMark(mark);
            }
        }
    }

    private void disableBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                buttons[r][c].setEnabled(false);
            }
        }
    }

    private void enableBoard() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                // only enable empty squares
                if (game.getBoard().getMark(r, c) == ' ') {
                    buttons[r][c].setEnabled(true);
                } else {
                    buttons[r][c].setEnabled(false);
                }
            }
        }
    }

    private void gameOver(String message) {
        // disable to prevent extra clicks while dialog open
        disableBoard();
        int choice = JOptionPane.showConfirmDialog(
                this,
                message + "\nDo you want to play again?",
                "Game Over",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            game.reset();
            updateUIFromModel();
            enableBoard();
        } else {
            System.exit(0);
        }
    }

    private class ButtonHandler implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            TTTTileButton btn = (TTTTileButton) e.getSource();
            int row = btn.getRow();
            int col = btn.getCol();

            MoveResult result = game.makeMove(row, col);
            switch (result) {
                case INVALID:
                    // illegal move (tile already taken)
                    JOptionPane.showMessageDialog(TicTacToeFrame.this,
                            "Illegal move! Square already taken.", "Illegal Move", JOptionPane.WARNING_MESSAGE);
                    break;
                case OK:
                    // normal move; update UI and continue
                    updateUIFromModel();
                    break;
                case WIN:
                    updateUIFromModel();
                    gameOver("Player " + game.getBoard().getMark(row, col) + " wins!");
                    break;
                case TIE:
                    updateUIFromModel();
                    gameOver("It's a tie!");
                    break;
            }
        }
    }
}
