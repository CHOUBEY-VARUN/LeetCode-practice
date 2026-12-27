class Solution {
    public int twoCitySchedCost(int[][] costs) {
        PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int n = costs.length;
        for (int i = 0; i < costs.length; i++) {
            int[] cost = costs[i];
            int diff = cost[0] - cost[1];
            q.offer(new int[] { diff, i });
        }

        int result = 0;
        for (int i = 1; i <= n; i++) {
            int[] cost = q.poll();
            if (i <= n / 2) {
                result += costs[cost[1]][0];
            } else {
                result += costs[cost[1]][1];
            }
        }
        return result;
    }
}