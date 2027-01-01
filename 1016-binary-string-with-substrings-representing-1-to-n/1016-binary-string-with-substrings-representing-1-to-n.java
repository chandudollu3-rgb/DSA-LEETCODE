class Solution 
{
    public boolean queryString(String s, int n) 
    {
     for(int i=1;i<=n;i++)
     {
      String x=Integer.toBinaryString(i);
      if(!s.contains(x))
      {
       return false;
      }
     }
     return true;
    }
}