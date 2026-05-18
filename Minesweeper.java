import java.util.*;

public class Minesweeper {
    private int rows;
    private int cols;
    private int mineCount;

    private boolean[][] mines;
    private boolean[][] revealed;
    private boolean[][] flagged;

    private boolean loss;

    public void initializeBoard(int r, int c, int m) {
        rows = r;
        cols = c;
        mineCount = m;

        mines = new boolean[rows][cols];
        revealed = new boolean[rows][cols];
        flagged = new boolean[rows][cols];

        loss = false;

        placeMinesRandomly();
    }

    private void placeMinesRandomly() {
        Random rand = new Random();
        int placed = 0;

        while (placed < mineCount) {
            int rr = rand.nextInt(rows);
            int cc = rand.nextInt(cols);

            if (!mines[rr][cc]) {
                mines[rr][cc] = true;
                placed++;
            }
        }
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getMineCount() {
        return mineCount;
    }

    public boolean isFlagged(int r, int c) {
        return flagged[r][c];
    }

    public boolean isRevealed(int r, int c) {
        return revealed[r][c];
    }

    public String revealCell(int r, int c) {
        if (flagged[r][c]) {
            return "FLAGGED";
        }

        if (revealed[r][c]) {
            return "NO_CHANGE";
        }

        revealed[r][c] = true;

        if (mines[r][c]) {
            loss = true;
            return "MINE";
        }

        int count = countAdjacentMines(r, c);

        if (count == 0) {
            return "EMPTY";
        }

        return "NUMBER";
    }

    public void flagCell(int r, int c) {
        if (!revealed[r][c]) {
            flagged[r][c] = !flagged[r][c];
        }
    }

    public int countAdjacentMines(int r, int c) {
        int count = 0;

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    if (mines[nr][nc]) {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public boolean checkWin() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!mines[r][c] && !revealed[r][c]) {
                    return false;
                }
            }
        }

        return !loss;
    }

    public boolean checkLoss() {
        return loss;
    }

    public void forceMine(int r, int c) {
        mines[r][c] = true;
    }

    public void forceEmptyCell(int r, int c) {
        mines[r][c] = false;
    }

    public void forceAdjacentMineCount(int r, int c, int count) {

        for (int rr = 0; rr < rows; rr++) {
            for (int cc = 0; cc < cols; cc++) {
                mines[rr][cc] = false;
            }
        }

        int placed = 0;

        for (int dr = -1; dr <= 1 && placed < count; dr++) {
            for (int dc = -1; dc <= 1 && placed < count; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }

                int nr = r + dr;
                int nc = c + dc;

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols) {
                    mines[nr][nc] = true;
                    placed++;
                }
            }
        }
    }

    public void forceWinState() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (!mines[r][c]) {
                    revealed[r][c] = true;
                }
            }
        }
    }
}
