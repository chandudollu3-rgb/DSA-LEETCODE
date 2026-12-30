class Solution {
    public boolean isPowerOfTwo(int n) 
    {
     int a=-1;
     if(n>0)
     {
      a=n&(n-1);
      return a==0;
     }
     return false;
    }
}