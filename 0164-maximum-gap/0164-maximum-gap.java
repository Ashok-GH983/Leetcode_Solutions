class Solution {
    public int maximumGap(int[] nums) {
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int ele:nums)
        {
            pq.add(ele);
        }
        int firstMax=pq.poll();
        int secondMax;
        int gap=0;
        while(!pq.isEmpty())
        {
            secondMax=pq.poll();
            gap=Math.max(gap,firstMax-secondMax);
            firstMax=secondMax;
        }
        return gap;
    }
}