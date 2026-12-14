class Solution {
    public int reverseBits(int n) {
        int sum=0;
        int i=31;
        while(n>0)
        {
            if((n&1)==1)
            {
                sum+=(1<<i);
            }
            i--;
            n>>=1;
        }
        return sum;
    }
}