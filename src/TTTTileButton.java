import javax.swing.JButton;

public class TTTTileButton extends JButton {
    private final int row;
    private final int col;

    public TTTTileButton(int row, int col) {
        super(" ");
        this.row = row;
        this.col = col;
        setFocusPainted(false);
        setFont(getFont().deriveFont(36f));
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    /**
     * Display the given mark (X/O/space).
     */
    public void setMark(char mark) {
        setText(String.valueOf(mark));
        // optional: disable if non-space
        setEnabled(mark == ' ');
    }
}
