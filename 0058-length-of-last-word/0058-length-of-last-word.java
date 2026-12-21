class Solution {
    public int lengthOfLastWord(String s) {
        String trimmed=s.trim();
        String [] words=trimmed.split(" ");
        String end=words[words.length-1];
        int count=0;
        for(int i=0;i<end.length();i++){
            count++;
        }
        return count;
    }
}