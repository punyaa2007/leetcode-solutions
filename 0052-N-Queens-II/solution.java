class Solution {
    int count = 0;

    public int totalNQueens(int n) {
        boolean[] col = new boolean[n];
        boolean[] diag = new boolean[2 * n - 1];
        boolean[] antiDiag = new boolean[2 * n - 1];

        solve(0, n, col, diag, antiDiag);
        return count;
    }

    public void solve(int row, int n, boolean[] col, boolean[] diag, boolean[] antiDiag) {
        if (row == n) {
            count++;
            return;
        }

        for (int c = 0; c < n; c++) {
            int d = row - c + n - 1;
            int ad = row + c;

            if (!col[c] && !diag[d] && !antiDiag[ad]) {
                col[c] = true;
                diag[d] = true;
                antiDiag[ad] = true;

                solve(row + 1, n, col, diag, antiDiag);

                col[c] = false;
                diag[d] = false;
                antiDiag[ad] = false;
            }
        }
    }
}