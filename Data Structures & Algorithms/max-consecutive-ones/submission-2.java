class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int res = 0;
        int max = 0;
        for(int i : nums) {
            if (i == 1) {
                max++;
                res = Math.max(res, max);
            }
            else{
                max = 0;
            }
        }
        return res;
    }
}