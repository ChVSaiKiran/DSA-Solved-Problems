class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        final long base = 1_000_000_001;

        Queue<Long> pq = new PriorityQueue<>();
        for(int i = 0; i < n; i++){
            pq.offer(capital[i] * base + profits[i]);
        }

        Queue<Integer> eligible = new PriorityQueue<>(Comparator.reverseOrder());
        while(k != 0){
            while(!pq.isEmpty() && (pq.peek()/base) <= w){
                eligible.offer((int)(pq.poll() % base));
            }

            if(!eligible.isEmpty()){
                w += eligible.poll(); k--;
            } else{
                break;
            }

        }

        return w;
    }
}