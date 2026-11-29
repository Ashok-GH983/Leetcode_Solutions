class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int freq[]=new int[1001];
        for(int i=0;i<nums1.length;i++)
        {
            freq[nums1[i]]++;
        }
        ArrayList<Integer> arr=new ArrayList<>();
        for(int ele:nums2)
        {
            if(freq[ele]>0)
            {
                arr.add(ele);
                freq[ele]--;
            }
        }
        int result[]=new int[arr.size()];
        for(int i=0;i<arr.size();i++)
        {
            result[i]=arr.get(i);
        }
        return result;
    }
}