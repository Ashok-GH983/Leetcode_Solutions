class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int freq1[]=new int[1001];
        int freq2[]=new int[1001];
        for(int i=0;i<nums1.length;i++)
        {
            freq1[nums1[i]]++;
        }
        for(int i=0;i<nums2.length;i++)
        {
            freq2[nums2[i]]++;
        }
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i=0;i<1001;i++)
        {
            int count=Math.min(freq1[i],freq2[i]);
            while(count>0)
            {
                arr.add(i);
                count--;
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