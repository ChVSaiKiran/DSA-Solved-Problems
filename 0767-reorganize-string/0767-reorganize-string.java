class Solution {
    public String reorganizeString(String s) {
        Map<Integer, Integer> mp = new HashMap<>();
        for(char ch : s.toCharArray()){
            mp.put((int)ch, mp.getOrDefault((int)ch, 0) + 1);
        }
        
        final int base = 123;
        Queue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        for(Map.Entry<Integer, Integer> entry : mp.entrySet()){
            int key = entry.getKey(), cnt = entry.getValue(), encoded = cnt * base + key;
            pq.offer(encoded);
        }

        int n = s.length(), cInd = 0;
        int[] occur = new int[base];
        Arrays.fill(occur, -1);

        Queue<Integer> q = new ArrayDeque<>();
        StringBuilder sb = new StringBuilder(n);

        while(true){
            while(!q.isEmpty() && occur[q.peek() % base] + 1 < cInd){
                pq.offer(q.poll());
            }

            if(pq.isEmpty()){
                break;
            }

            int item = pq.poll(), cnt = item / base, key = item % base;
            sb.append((char)key); occur[key] = cInd++;

            if(cnt > 1){
                q.offer((cnt - 1) * base + key);
            }
        }

        return sb.length() == n ? sb.toString() : "";
    }
}