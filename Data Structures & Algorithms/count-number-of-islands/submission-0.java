class Solution {
    int[] x={-1,1,0,0};
    int[] y={0,0,-1,1};
    public int numIslands(char[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int count=0;
        boolean[][] visited=new boolean[m][n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(isValid(i,j,m,n) && grid[i][j]=='1' && visited[i][j]==false){
                    dfs(grid,i,j,m,n,visited);
                    count++;
                }
            }
        }
        return count;
    }
    public boolean isValid(int i,int j,int m,int n){
        if(i<0||i>=m||j<0||j>=n){
            return false;
        }
        return true;
    }
    public void dfs(char[][] grid,int row,int col,int m,int n,boolean[][] visited){
        visited[row][col]=true;
        for(int k=0;k<4;k++){
            int newRow=row+x[k];
            int newCol=col+y[k];
            if(isValid(newRow,newCol,m,n) && grid[newRow][newCol]=='1' && visited[newRow][newCol]==false){
                dfs(grid,newRow,newCol,m,n,visited);
            }
        }
    }
}
