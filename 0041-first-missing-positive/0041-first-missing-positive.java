class Solution {
    public boolean bs(int arr[],int ele)
    {
        int low=0,high=arr.length-1;
        while(low<=high)
        {
            int mid=low+(high-low)/2;
            if(arr[mid]==ele)
            {
                return true;
            }
            else if(arr[mid]<ele)
            {
                low=mid+1;
            }
            else{
                high=mid-1;
            }
        }
        return false;
    }
    public int firstMissingPositive(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=0;i<=n;i++)
        {
            if(!bs(nums,i+1))
            {
                return i+1;
            }
        }
        return 0;
    }
}