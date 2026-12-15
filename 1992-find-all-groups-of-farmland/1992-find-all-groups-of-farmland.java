class Solution {
    public int[][] findFarmland(int[][] land) {
        int n=land.length;
        int m=land[0].length;
        List<int[]>result=new ArrayList<>();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                if(land[i][j]==1){
                    int r=i,l=j;
                    while(r+1<n && land[r+1][l]==1)r++;
                    while(l+1<m && land[r][l+1]==1)l++;
                    for(int k=i;k<=r;k++){
                        for(int p=j;p<=l;p++){
                            land[k][p]=0;
                        }
                    }
                    result.add(new int[]{i,j,r,l});
                }
            }
        }
        return  result.toArray(new int [0][]);
    }
}