class Solution {
    public int smallestChair(int[][] times, int targetFriend) {
        int n = times.length;
        final long base = 1_00_001;
        Queue<Long> occupied = new PriorityQueue<>();
        Queue<Integer> avaliable = new PriorityQueue<>();

        Integer[] indices = new Integer[n];
        for(int i = 0; i < n; i++){
            indices[i] = i;
        }

        int maxSeatIndex = 0;
        Arrays.sort(indices, (a, b) -> Integer.compare(times[a][0], times[b][0]));
        for(int ind : indices){
            long startTime = (long)times[ind][0], endTime = (long)times[ind][1];
            while(!occupied.isEmpty() && (occupied.peek() / base) <= startTime){
                avaliable.offer((int)(occupied.poll() % base));
            }

            int seatIndex = -1;
            if(!avaliable.isEmpty()){
                seatIndex = avaliable.poll();
            } else{
                seatIndex = maxSeatIndex++;
            }

            if(startTime == times[targetFriend][0]){
                return seatIndex;
            }

            occupied.offer((endTime * base) + seatIndex);
        }

        return -1;
    }
}