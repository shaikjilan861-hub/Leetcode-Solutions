class Solution {
    public int mySqrt(int x) {
      long low=0;
      long mid=0;
      long high=x;
    if(x==0 || x==1){
        return x;
    }
      for(int i=0;i<100;i++){
        mid=(low+high)/2;
        if(mid*mid > x){
            high=mid;
        }
        else{
            low=mid;
        }
      }
      return (int) low;
    }
    
}