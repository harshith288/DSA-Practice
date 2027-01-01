class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0,1);
        int sum = 0;
        int count=0;
        
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int rem = ((sum % k)+k)%k;
            count = count + hm.getOrDefault(rem, 0);
            hm.put(rem, hm.getOrDefault(rem, 0) + 1);
            
        }
        return count;
    }
}
