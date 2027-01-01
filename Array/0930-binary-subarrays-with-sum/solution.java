class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n=nums.length;
        int count=0;
        int[] ps=new int[n];
        ps[0]=nums[0];
        for(int i=1;i<n;i++){
            ps[i]=nums[i]+ps[i-1];

        }
        for(int i=0;i<n;i++){
             int sum=0;
            for(int j=i;j<n;j++){
                sum=ps[j];
                if(i!=0){
                    sum=ps[j]-ps[i-1];
                }
                if(sum==goal){
                    count++;
                }
            }

        }
        return count;
    }
}
