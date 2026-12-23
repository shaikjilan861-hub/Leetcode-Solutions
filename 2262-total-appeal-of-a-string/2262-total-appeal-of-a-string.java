import java.util.*;

class Solution {
    public long appealSum(String s) {

        long total = 0;
        int n = s.length();

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            int prev = map.getOrDefault(ch, -1);

            total += (long)(i - prev) * (n - i);

            map.put(ch, i);
        }

        return total;
    }
}