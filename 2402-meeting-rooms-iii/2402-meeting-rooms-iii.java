class Solution {
    public int mostBooked(int n, int[][] meetings) {
        Queue<Integer> avaliable = new PriorityQueue<>();
        for(int i = 0; i < n; i++){
            avaliable.offer(i);
        }

        int[] freq = new int[n];
        final long base = 5_00_001;

        int cInd = 0, m = meetings.length;
        Queue<Long> occupied = new PriorityQueue<>();
        Arrays.sort(meetings, (a, b) -> Integer.compare(a[0], b[0]));
        long time = meetings[0][0];
        while(cInd < m){
            while(!occupied.isEmpty() && (occupied.peek() / base) <= time){
                avaliable.offer((int) (occupied.poll() % base));
            }

            while(!avaliable.isEmpty() && cInd < m && meetings[cInd][0] <= time){
                int room = avaliable.poll(); freq[room]++;
                int duration = meetings[cInd][1] - meetings[cInd][0];
                occupied.offer((time + duration) * base + room); cInd++;
            }
            
            if (cInd < m && !avaliable.isEmpty()) { //rooms avaliable, so jump to next meeting
                time = meetings[cInd][0];
            } else if (!occupied.isEmpty()) { // rooms not avaliable, so jump to next free up meeting
                time = occupied.peek() / base;
            }
        }

        int resInd = 0;
        for(int i = 1; i < n; i++){
            if(freq[i] > freq[resInd]){
                resInd = i;
            }
        }

        return resInd;
    }
}