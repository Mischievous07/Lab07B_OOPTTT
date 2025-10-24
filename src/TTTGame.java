public class TTTGame {
    private final TTTBoard board;
    private char currentPlayer;
    private int moveCount;

    public TTTGame() {
        board = new TTTBoard();
        reset();
    }

    public TTTBoard getBoard() {
        return board;
    }

    public char getCurrentPlayer() {
        return currentPlayer;
    }

    public int getMoveCount() {
        return moveCount;
    }

    public void reset() {
        board.clear();
        currentPlayer = 'X';
        moveCount = 0;
    }

    /**
     * Attempt to make a move at (row,col). Returns MoveResult describing the outcome.
     * Row/col are 0-based.
     */
    public MoveResult makeMove(int row, int col) {
        if (!board.isValidMove(row, col)) {
            return MoveResult.INVALID;
        }
        board.setMark(row, col, currentPlayer);
        moveCount++;

        // Check for win starting at move 5
        if (moveCount >= 5 && board.isWin(currentPlayer)) {
            return MoveResult.WIN;
        }

        // Check tie at move 7 and beyond (but classical tie is when board full)
        if (moveCount >= 7 && board.isTie()) {
            return MoveResult.TIE;
        }

        // If board is full but we didn't detect earlier, check tie
        if (board.isTie()) {
            return MoveResult.TIE;
        }

        // otherwise valid move, switch player and continue
        switchPlayer();
        return MoveResult.OK;
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
}
