public class TTTBoard {
    private static final int SIZE = 3;
    private final char[][] grid;

    public TTTBoard() {
        grid = new char[SIZE][SIZE];
        clear();
    }

    public void clear() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                grid[r][c] = ' ';
            }
        }
    }

    public int getSize() {
        return SIZE;
    }

    public char getMark(int row, int col) {
        return grid[row][col];
    }

    /**
     * Attempt to set a mark. Returns true if successful, false if invalid.
     */
    public boolean setMark(int row, int col, char player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        grid[row][col] = player;
        return true;
    }

    public boolean isValidMove(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) return false;
        return grid[row][col] == ' ';
    }

    public boolean isWin(char player) {
        // rows
        for (int r = 0; r < SIZE; r++) {
            if (grid[r][0] == player && grid[r][1] == player && grid[r][2] == player) return true;
        }
        // cols
        for (int c = 0; c < SIZE; c++) {
            if (grid[0][c] == player && grid[1][c] == player && grid[2][c] == player) return true;
        }
        // diagonals
        if (grid[0][0] == player && grid[1][1] == player && grid[2][2] == player) return true;
        if (grid[0][2] == player && grid[1][1] == player && grid[2][0] == player) return true;

        return false;
    }

    public boolean isTie() {
        // If any cell empty -> not a tie (tie concept here is no empty + no win)
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] == ' ') return false;
            }
        }
        return true;
    }
}
