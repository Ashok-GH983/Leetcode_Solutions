class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        int minValue=Integer.MAX_VALUE,minindex=0;
        long forward=0,backward=0;
        for(int i=0;i<n;i++)
        {
            backward+=nums[i];
        }
        for(int i=0;i<n;i++)
        {
            forward+=nums[i];
            backward-=nums[i];

            nums[i]=(int)Math.abs((forward/(i+1))-(backward/(n-i-1!=0?n-i-1:1)));
            if(nums[i]<minValue)
            {
                minValue=nums[i];
                minindex=i;
            }
        }
        return minindex;
    }
}