class Solution {
    public int minCostConnectPoints(int[][] points) {
        boolean[] visited = new boolean[points.length];
        PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[3]));
        q.offer(new int[] { 0, points[0][0], points[0][1], 0 });
        int totalCost = 0;
        int totalConnected = 0;

        while (!q.isEmpty()) {
            int[] point = q.poll();
            if (visited[point[0]])
                continue;
            visited[point[0]] = true;
            totalCost += point[3];
            totalConnected++;
            if(totalConnected == points.length)return totalCost;
            int xi = point[1];
            int yi = point[2];

            for (int i = 0; i < points.length; i++) {
                if (visited[i])
                    continue;
                int xj = points[i][0];
                int yj = points[i][1];
                int cost = Math.abs(xi - xj) + Math.abs(yi - yj);
                q.offer(new int[] { i, xj, yj, cost });
            }
        }
        return -1;
    }
}