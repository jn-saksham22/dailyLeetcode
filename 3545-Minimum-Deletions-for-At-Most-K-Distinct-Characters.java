class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for(char c: s.toCharArray()) freq[c - 'a']++;

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for(int x : freq){
            if(x > 0) pq.offer(x);
        }

        int ans = 0;
        while(pq.size() > k) ans += pq.poll();

        return ans;
}
}