class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length, n = grid[0].length;
        int[][] dis = new int[m][n];
        
        final int base = 1_000_000_001;
        for(int[] row : dis){
            Arrays.fill(row, base);
        }

        Queue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        for(int i = 0; i < m; i++){
            if((grid[i][0] & 8) == 8){
                pq.offer(new int[]{i, 0, 1});       dis[i][0] = 1;
            }
            if((grid[i][n - 1] & 2) == 2){
                pq.offer(new int[]{i, n - 1, 1});   dis[i][n - 1] = 1;
            }
        }

        for(int i = 0; i < n; i++){
            if((grid[0][i] & 1) == 1){
                pq.offer(new int[]{0, i, 1});       dis[0][i] = 1;
            }
            if((grid[m - 1][i] & 4) == 4){
                pq.offer(new int[]{m - 1, i, 1});   dis[m - 1][i] = 1;
            }
        }

        int[] dx = new int[]{-1, 0, 1, 0};
        int[] dy = new int[]{0, 1, 0, -1};
        int[] d = new int[]{1, 2, 4, 8};
        while(!pq.isEmpty()){
            int[] item = pq.poll();
            int x = item[0], y = item[1], cnt = item[2], gVal = grid[x][y];
            if(dis[x][y] < cnt) continue;
            for(int i = 0; i < 4; i++){
                int nx = x + dx[i], ny = y + dy[i];
                if(((gVal & d[i]) == d[i]) && (nx >= 0 && nx < m && ny >= 0 && ny < n) && (dis[nx][ny] > cnt + 1)){
                    dis[nx][ny] = cnt + 1;
                    pq.offer(new int[]{nx, ny, cnt + 1});
                }
            }
        }

        int x = target[0], y = target[1];
        return dis[x][y] == base ? -1 : dis[x][y];
    }
}