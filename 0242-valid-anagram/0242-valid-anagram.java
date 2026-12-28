class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            char sh=t.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
            map.put(sh, map.getOrDefault(sh, 0) - 1);
        }
          for (int count : map.values()) {
            if (count != 0) {
                return false;
            }
        }

        return true;

    }
}