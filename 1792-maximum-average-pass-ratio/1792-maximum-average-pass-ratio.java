class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        Queue<int[]> pq = new PriorityQueue<>((a, b) -> {
            double gain1 = ((double)(a[0] + 1) / (a[1] + 1)) - ((double)a[0] / a[1]);
            double gain2 = ((double)(b[0] + 1) / (b[1] + 1)) - ((double)b[0] / b[1]);
            return Double.compare(gain2, gain1);
        });

        int n = classes.length, cnt = 0; double sum = 0;
        for(int i = 0; i < n; i++){
            if(classes[i][0] == classes[i][1]){
                sum++; cnt++;
            } else{
                pq.offer(classes[i]);
            }
        }

        while(extraStudents > 0 && !pq.isEmpty()){
            int[] item = pq.poll(); item[0]++; item[1]++;
            pq.offer(item); extraStudents--;
        }

        while(!pq.isEmpty()){
            int[] item = pq.poll();
            double pass = item[0], total = item[1];
            sum += (pass/total); cnt++;
        }

        return sum / cnt;
    }
}