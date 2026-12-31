class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer,Integer> map=new HashMap<>();
        int c=0,max=0;
        for(int i=0;i<edges.length;i++)
        {
            for(int j=0;j<edges[i].length;j++)
            {
                int ele=edges[i][j];
                map.put(ele,map.getOrDefault(ele,0)+1);
                if(map.get(ele)>c)
                {
                    c=map.get(ele);
                    max=ele;
                }
            }
        }
        return max;
    }
}