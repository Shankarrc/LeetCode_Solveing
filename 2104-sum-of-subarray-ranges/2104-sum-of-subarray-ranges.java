class Solution {
    public long subArrayRanges(int[] nums) {
        int  n=nums.length;
        long sum=0;
    for(int i=0;i<n;i++){
        int minn=Integer.MAX_VALUE;
        int maxx=Integer.MIN_VALUE;
        for(int j=i;j<n;j++){

            minn=Math.min(minn,nums[j]);
            maxx=Math.max(maxx,nums[j]);
            sum+=(long)maxx-minn;
        }
    }
    return sum;
    }
}