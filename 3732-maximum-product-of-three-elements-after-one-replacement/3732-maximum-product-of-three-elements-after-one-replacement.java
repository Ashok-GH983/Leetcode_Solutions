class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long neg=-100000;
        long pos=100000;
        long max=0;
        max=Math.max(nums[0]*nums[1]*pos,Math.max(neg*nums[n-1]*nums[0],Math.max((neg*nums[0]*nums[1]),(pos*nums[n-1]*nums[n-2]))));
        return max;    
    }
}