class Solution {
    class pair {
        int no;
        int freq;

         pair() {

        }

         pair(int no, int freq) {
            this.no = no;
            this.freq = freq;
        }
    }

    public int minDeletion(String s, int k) {
        PriorityQueue<pair> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.freq, b.freq));
        int n = s.length();
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            freq[s.charAt(i) - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                pq.add(new pair(i, freq[i]));
            }
        }
        int ans = 0;
        while (pq.size() > k) {
            pair temp = pq.remove();
            ans += temp.freq;
        }
        return ans;
    }
}