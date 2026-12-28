class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb=new StringBuilder();
        String sl=s.toLowerCase();
        for(int i=0;i<sl.length();i++){
            char ch=sl.charAt(i);
            if(ch>='a' && ch<='z' || ch>='0' && ch<='9'){
                sb.append(ch);
            }
        }
        String out=sb.toString();
        String rev=sb.reverse().toString();
        if(out.equals(rev)){
            return true;
        }
        else{
            return false;
        }
    }
}