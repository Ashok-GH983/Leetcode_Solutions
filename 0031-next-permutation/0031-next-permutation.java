class Solution {
    public static void swap(int[] nums,int index,int pivot)
    {
        int temp=nums[index];
        nums[index]=nums[pivot];
        nums[pivot]=temp;
    }
    public static void reverse(int[] nums,int start,int end)
    {
        while(start<=end)
        {
            int temp=nums[start];
            nums[start]=nums[end];
            nums[end]=temp;
            start++;
            end--;
        }
    }
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int index=-1;
        for(int i=n-2;i>=0;i--)
        {
            if(nums[i]<nums[i+1])
            {
                index=i;
                break;
            }
        }
        if(index==-1)
        {
            reverse(nums,0,n-1);
            return;
        }
        int pivot=-1;
        for(int i=n-1;i>index;i--)
        {
            if(nums[i]>nums[index])
            {
                pivot=i;
                break;
            }
        }
        swap(nums,index,pivot);
        reverse(nums,index+1,n-1);
        return;
    }
}