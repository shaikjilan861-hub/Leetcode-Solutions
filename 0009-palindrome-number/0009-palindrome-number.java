class Solution {
    public boolean isPalindrome(int x) {
        int real=x;
        int reverse=0;
        while(real>0){
            int last= real%10;
            reverse=reverse*10+last;
            real=real/10;
           

        }
        if(reverse==x){
          return true;
        }
        else{
            return false;
        }

    }
}