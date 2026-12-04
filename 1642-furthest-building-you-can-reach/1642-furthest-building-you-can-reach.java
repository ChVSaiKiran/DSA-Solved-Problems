class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        int n = heights.length;
        Queue<Integer> pq = new PriorityQueue<>();
        for(int i = 0; i < n - 1; i++){
            if(heights[i] >= heights[i + 1]) continue;
            pq.offer(heights[i + 1] - heights[i]);
            if(pq.size() > ladders){
                bricks -= pq.poll();
                if(bricks < 0){
                    return i;
                }
            }
        }
        return n - 1;
    }
}