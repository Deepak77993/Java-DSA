class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        int low = 0;
        int ans = 0;

        for (int high = 0; high < s.length(); high++) {

            char x = s.charAt(high);

            while (map.containsKey(x)) {

                char y = s.charAt(low);

                map.put(y, map.getOrDefault(y, 0) - 1);

                if (map.get(y) == 0) {
                    map.remove(y);
                }

                low++;
            }

            map.put(x, map.getOrDefault(x, 0) + 1);

            int len = high - low + 1;

            ans = Math.max(ans, len);
        }

        return ans;
    }
}