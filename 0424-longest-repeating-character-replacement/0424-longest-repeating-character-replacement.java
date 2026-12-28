class Solution {
    public int characterReplacement(String s, int k) {

        int low = 0;
        int ans = 0;
        int max_freq = 0;

        int arr[] = new int[256];

        for (int high = 0; high < s.length(); high++) {

            char x = s.charAt(high);

            arr[x]++;

            max_freq = Math.max(max_freq, arr[x]);

            int len = high - low + 1;

            int diff = len - max_freq;

            while (diff > k) {

                char y = s.charAt(low);

                arr[y]--;

                low++;

                len = high - low + 1;

                diff = len - max_freq;
            }

            ans = Math.max(ans, len);
        }

        return ans;
    }
}