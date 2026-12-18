class NumMatrix {
    private final int[][] tree;
    private final int[][] nums;
    private final int m, n;
    


    public NumMatrix(int[][] matrix) {
        m = matrix.length;
        n = matrix[0].length;
        tree = new int[m + 1][n + 1];
        nums = new int[m][n];

        // Step 1 : copy values in (shifted to 1- indexed) and record originals
        for(int r = 0; r < m; r++){
            for(int c = 0; c < n; c++){
                nums[r][c] = matrix[r][c];
                tree[r + 1][c + 1] = matrix[r][c];
            }
        }

        // Step 2: build a 1D BIT along each row (push to column parent)
        for(int i = 1; i <= m; i++){
            for(int j = 1; j <= n; j++){
                int parentCol = j + (j & -j);
                if(parentCol <= n){
                    tree[i][parentCol] += tree[i][j];
                }
            }
        }

        // Step 3: push each finished row into it's row parent
        for(int i = 1; i <= m; i++){
            int parentRow = i + (i & -i);
            if(parentRow <= m){
                for(int j = 1; j <= n; j++){
                    tree[parentRow][j] += tree[i][j];
                }
            }        
        }
    }
    
    public void update(int row, int col, int val) {
        int delta = val - nums[row][col];
        nums[row][col] = val;
        for(int i = row + 1; i <= m; i += i & -i){
            for(int j = col + 1; j <= n; j += j & -j){
                tree[i][j] += delta;
            }
        }
    }

    private int query(int row, int col) {
        int sum = 0;
        for(int i = row + 1; i > 0; i -= i & -i){
            for(int j = col + 1; j > 0; j -= j & -j){
                sum += tree[i][j];
            }
        }
        return sum;
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {
        return query(row2, col2) - query(row1 - 1, col2) 
        - query(row2, col1 - 1)
        + query(row1 -1, col1 -1);
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * obj.update(row,col,val);
 * int param_2 = obj.sumRegion(row1,col1,row2,col2);
 */
