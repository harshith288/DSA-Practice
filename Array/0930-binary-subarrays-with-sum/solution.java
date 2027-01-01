class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int n=nums.length;
        int count=0;
        int[] ps=new int[n];
        ps[0]=nums[0];
        HashMap<Integer,Integer> hm=new HashMap<>();
        hm.put(0,1);
        for(int i=1;i<n;i++){
            ps[i]=nums[i]+ps[i-1];

        }
        int currentSum;
        for(int i=0;i<n;i++){
            currentSum=ps[i];
            if (hm.containsKey(currentSum - goal)) {
                count += hm.get(currentSum - goal);
            }
            hm.put(currentSum, hm.getOrDefault(currentSum, 0) + 1);
            
        }
        return count;
    }
}
