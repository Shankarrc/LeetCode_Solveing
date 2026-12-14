class Solution {
    public int countPyramids(int[][] grid) {
        int  result=pyramid(grid);
        flip(grid);
        result+=pyramid(grid);
        return result;
    }
    public int  pyramid(int [][]grid){
        int n=grid.length;
        int m=grid[0].length;

        int dp[][]=new int[n][m];
        int tot=0;
         for(int [] row:dp)Arrays.fill(row,-1);
        for(int i=n-1;i>=0;i--){
            for(int j=m-1;j>=0;j--){

                if(grid[i][j]==1){
                     if(n-1==i || j==0||m-1==j){
                    dp[i][j]=0;
                }
                else{
                    dp[i][j]=Math.min(dp[i+1][j-1],Math.min(dp[i+1][j],dp[i+1][j+1]))+1;
                }
                tot+=dp[i][j];


                }
               

            }
        }
        return tot;
    }
private void flip(int grid[][]){
        int top=0;
        int bottom=grid.length-1;
        while(top<bottom){
            int temp[]=grid[top];
            grid[top]=grid[bottom];
            grid[bottom]=temp;
            top++;
            bottom--;
        }
    }
    
}
