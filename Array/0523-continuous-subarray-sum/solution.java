class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        hm.put(0, -1); // as we know 0 is the multiple of every number
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int rem = sum % k;
            if (hm.containsKey(rem)) {//checking the index of preappeared reminder
              if (i - hm.get(rem) >= 2) {//required size of array should must be >2 
                    return true;
                    }
            } else {
                hm.put(rem, i);
            }
        }
        return false;
    }
}
