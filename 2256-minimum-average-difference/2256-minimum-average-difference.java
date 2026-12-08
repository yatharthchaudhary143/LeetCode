class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;

        long[] prefix=new long[n];
        prefix[0]=nums[0];
        long[] suffix=new long[n];
        suffix[n-1]=nums[n-1];

        for (int i=1; i<n; i++){
            prefix[i]=prefix[i-1]+nums[i];
        }

        for (int i=2; i<=n; i++){
            suffix[n-i]=suffix[n-i+1]+nums[n-i];
        }

        long res=Integer.MAX_VALUE;
        int ind=-1;

        for (int i=0; i<n; i++){
            long avgL=prefix[i]/(i+1);
            long avgR=0;
            if (i!=n-1){
                avgR=suffix[i+1]/(n-i-1);
            }
            
            long diff=Math.abs(avgL-avgR);

            if (diff<res){
                res=diff;
                ind=i;
            }
        }

        return ind;


    }



}