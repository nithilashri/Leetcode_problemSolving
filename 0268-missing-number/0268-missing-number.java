class Solution {
    public int missingNumber(int[] nums) {
        int n= nums.length;
        int count= (n*(n+1))/2;
        int sums =0;
        for(int i=0;i<nums.length;i++){
            sums = sums+nums[i];

        }
        return (count-sums);
    }
}